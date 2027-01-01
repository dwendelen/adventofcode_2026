package day07

import utils.asResource

fun main() {
//    val file = "day07/example.txt"
    val file = "day07/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val expressions: List<Expression> = lines.map { line ->
        val pieces = line.split(" ")
            if (pieces[2] == "at") {
                val me = pieces[0]
                val xy = pieces[3].split(",")
                    .map { it.toInt() }
                val x = xy[0]
                val y = xy[1]
                At(me, XY(x, y))
            } else if (pieces[3] == "from") {
                val me = pieces[0]
                val ref = pieces[4]
                val dxy = pieces[2].split(",")
                    .map { it.toInt() }
                val dx = dxy[0]
                val dy = dxy[1]
                From(me, ref, XY(dx, dy))
            } else if (pieces[2] == "between") {
                val me = pieces[0]
                val ref1 = pieces[3]
                val ref2 = pieces[5]
                Between(me, ref1, ref2)
            } else {
                throw IllegalArgumentException()
            }
    }
    
    val allRefs = expressions
        .flatMap {
            refsFor(it)
        }
        .distinct()
    
    val xMatrix = expressions.map { 
        MutableList(allRefs.size) { 0L }
    }.toMutableList()
    val xSol = expressions.map { 0L }
        .toMutableList()

    val yMatrix = expressions.map {
        MutableList(allRefs.size) { 0L }
    }.toMutableList()
    val ySol = expressions.map { 0L }
        .toMutableList()


    expressions.forEachIndexed { idx, expr -> 
        when(expr) {
            is At -> {
                val idxMe = allRefs.indexOf(expr.me)
                xMatrix[idx][idxMe] = 1L
                yMatrix[idx][idxMe] = 1L
                xSol[idx] = expr.xy.x.toLong()
                ySol[idx] = expr.xy.y.toLong()
            }
            is Between -> {
                val idxMe = allRefs.indexOf(expr.me)
                val idx1 = allRefs.indexOf(expr.ref1)
                val idx2 = allRefs.indexOf(expr.ref2)
                xMatrix[idx][idx1] = 1L
                xMatrix[idx][idxMe] = -2L
                xMatrix[idx][idx2] = 1L
                yMatrix[idx][idx1] = 1L
                yMatrix[idx][idxMe] = -2L
                yMatrix[idx][idx2] = 1L
            }
            is From -> {
                val idxMe = allRefs.indexOf(expr.me)
                val idxRef = allRefs.indexOf(expr.ref)
                xMatrix[idx][idxMe] = 1L
                xMatrix[idx][idxRef] = -1L
                xSol[idx] = expr.delta.x.toLong()
                yMatrix[idx][idxMe] = 1L
                yMatrix[idx][idxRef] = -1L
                ySol[idx] = expr.delta.y.toLong()
            }
        }
    }
    
    gaussianElimination2(xMatrix, xSol)
    gaussianElimination2(yMatrix, ySol)
    
    val idx = allRefs.indexOf("X")
    val rowX = xMatrix.single { row ->
        row[idx] != 0L
    }
    val rowXIdx = xMatrix.indexOf(rowX)
    val x = xSol[rowXIdx]/rowX[idx]
    
    val rowY = yMatrix.single { row ->
        row[idx] != 0L
    }
    val rowYIdx = yMatrix.indexOf(rowY)
    val y = ySol[rowYIdx]/rowY[idx]
    println("$x,$y")
}

fun refsFor(expression: Expression): List<String> = when (expression) {
    is At -> listOf(expression.me)
    is From -> listOf(expression.me, expression.ref)
    is Between -> listOf(expression.me, expression.ref1, expression.ref2)
}

sealed interface Expression
data class At(
    val me: String,
    val xy: XY
): Expression
data class Between(
    val me: String,
    val ref1: String,
    val ref2: String,
): Expression
data class From(
    val me: String,
    val ref: String,
    val delta: XY
): Expression

data class XY(
    val x: Int,
    val y: Int
)

fun gaussianElimination2(matrix: MutableList<MutableList<Long>>, sol: MutableList<Long>) {
    val rows = matrix.size
    val cols = matrix[0].size
    var spilRow = 0
    var spilCol = 0
    while (spilRow < rows && spilCol < cols) {
//        print(matrix, sol)
        var idx = spilRow
        while (idx < rows && matrix[idx][spilCol] == 0L) {
            idx++
        }
        if (idx == rows) {
            spilCol++
            continue
        }

        if (idx != spilRow) {
            val tmp = matrix[spilRow]
            matrix[spilRow] = matrix[idx]
            matrix[idx] = tmp
            val tmp2 = sol[spilRow]
            sol[spilRow] = sol[idx]
            sol[idx] = tmp2
            continue
        }
        for (r in 0 until rows) {
            if (r != spilRow) {
                for (c in /*spilCol + 1*/ 0 until cols) {
                    if (c != spilCol) {
                        matrix[r][c] = matrix[r][c] * matrix[spilRow][spilCol] - matrix[r][spilCol] * matrix[spilRow][c]
                    }
                }
                sol[r] = sol[r] * matrix[spilRow][spilCol] - matrix[r][spilCol] * sol[spilRow]
                matrix[r][spilCol] = 0
            }
            while(matrix[r].all { it % 2 == 0L } && sol[r] % 2 == 0L) {
                matrix[r] = matrix[r].map { it / 2 }.toMutableList()
                sol[r] = sol[r] / 2
            }
        }
        spilRow++
        spilCol++
    }
}

private fun print(
    redMatrix: List<List<Long>>,
    redSol: List<Long>
) {
    val padding = redMatrix.maxOf { it.maxOf { it.toString().length } }
    redMatrix.forEachIndexed { r, row ->
        row.forEachIndexed { c, v ->
            print(v.toString().padStart(padding, ' '))
            print(" ")
        }
        print("| ")
        print(redSol[r])
        println()
    }
    println()
}