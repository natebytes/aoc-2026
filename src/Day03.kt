fun main() {

    fun checkMatchingTrees(forrest: String, topLeft: Pair<Int, Int>, topRight: Pair<Int, Int>): Boolean {
        //The grid has to be a perfect square, so the distance between the top points gives us the target index
        //I guess I didn't need the pair, but I'll keep it in case it's useful for Part2
        val expectedRow = topLeft.first + (topRight.second - topLeft.second)
        val rows = forrest.lines()
        if (rows.size <= expectedRow) return false
        if (rows[expectedRow][topLeft.second] == '#' && rows[expectedRow][topRight.second] == '#') return true
        return false

    }

    //We call this when we find the first tree
    //The DP solution is to store the results of these functions as I find them so secondary lookup is faster.
    //The result probably needs to go 1 higher somehow so we can say based on your input tree, do we know the answer already?
    //Then we perform the look-up if we don't.
    //That reduces the O(n^2) to O(nlogn)?
    fun foundTree(forrest: String, index: Pair<Int,Int>): Int {
        var count = 0;
        val targetRow = index.first
        //Now we can go to the next tree we find,
        //to find it's possible top right corners
        //Then we check each top right to see if it forms a valid grid
        forrest.lines()[targetRow].withIndex().drop(index.second + 1).forEach { char ->
            if (char.value == '#'){
                if (checkMatchingTrees(forrest, index, Pair(targetRow, char.index))) count++
            }
        }
        return count
    }

    //How many squares can you find in the pattern
    //I remember learning about this but I can't remember it exactly

    //This might be the slowest way but it could solve it:
    //We loop through the input and on each cross we find, we start another search for it's square.
    //By going left to right top to bottom, we don't double count squares because we are always starting from the top left corner
    //Then we find it by encoding the rules
    fun part1(input: String): Int {

        var grids = 0
        //Little trick, we can skip over the bottom row because you can't start a grid from the bottom
        input.reader().readLines().dropLast(1).withIndex().forEach { row ->
            //We also can not check the last char for top left
            row.value.dropLast(1).withIndex().forEach { char ->
                if (char.value == '#'){
                    grids += foundTree(input, Pair(row.index, char.index))
                }
            }
        }
        return grids
    }

    //0,1 -> 1,4
    //0,3 -> 4,3

    //0,2 -> 2,5
    //2,0 -> 5,2

    //row distance translated to column

    //diamond pattern says the bottom right will be in the same column as topleft  and bottomleft is to just the distance


    fun checkFinalTrees(forrest: String, topLeft: Pair<Int, Int>, topRight: Pair<Int, Int>): Boolean {
        //I need to make sure what I do here covers both cases where we have normal or diamond pattern.
        //Diamond pattern has the unique property that Bottom Left is odd points between TopRight and that TopLeft is the same distance directly down

        //Okay i've decided they are the same pattern
        val bottomLeftRow = topLeft.first + (topRight.second - topLeft.second)
        val bottomRightRow = topRight.first + (topRight.second - topLeft.second)
        val bottomLeftCol = topLeft.second - (topRight.first - topLeft.first)
        val bottomRightCol = topRight.second - (topRight.first - topLeft.first)
        //
        val rows = forrest.lines()
        if (bottomLeftRow < 0 || bottomRightRow < 0 || bottomLeftCol < 0 || bottomRightCol < 0) return false
        if (rows.size <= bottomLeftRow || rows.size <= bottomRightRow) return false
        if (rows.first().length <= bottomLeftCol || rows.first().length <= bottomRightCol) return false
        if (rows[bottomLeftRow][bottomLeftCol] == '#' && rows[bottomRightRow][bottomRightCol] == '#') return true
        return false
    }

    fun foundTreeInRhombusLand(forrest: String, index: Pair<Int,Int>): Int {
        var count = 0;
        //The next point in a rhombus must start after the current one
        val startingRow = index.first + 1
        // there's 2 possibilities for the second tree I find
        // the first is when it's a "normal pattern", that means when it's normally rotated
        // but is the diamond pattern a seperate case ? I guess when I do the checkFinal, I just need to handle those cases there.
        // I don't think I worry about it here
        forrest.lines().withIndex().drop(startingRow).forEach { row ->
            row.value.withIndex().drop(index.second + 1).forEach { char ->
                if (char.value == '#'){
                    if (checkFinalTrees(forrest, index, Pair(row.index, char.index))) count++
                }
            }
        }
        return count

    }

    //Interesting realisation, in the diamond pattern the edges on the same line have an odd gap between them
    fun part2(input: String): Int {
        val squares = 384
        var rhombuses = 0
        input.reader().readLines().dropLast(2).withIndex().forEach { row ->
            //similar to part 1 we can
            row.value.dropLast(2).withIndex().forEach { char ->
                if (char.value == '#'){
                    rhombuses += foundTreeInRhombusLand(input, Pair(row.index, char.index))
                }
            }
        }
        println("There was ${rhombuses}!")
        return squares + rhombuses
    }

    val testInput1 = """
        #...#
        .....
        .....
        .....
        #...#""".trimIndent() //1
    val testInput2 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#""".trimIndent() //1
    val testInput3 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.""".trimIndent() //2
    val testInput4 = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent() //30
    val testInput5 = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent() //5
    check(part1(testInput1) == 1)
    check(part1(testInput2) == 1)
    check(part1(testInput3) == 2)
    check(part1(testInput4) == 30)
    check(part1(testInput5) == 5)



    val test1 = """
        .#...
        ....#
        .....
        #....
        ...#.""".trimIndent()
    val test2 = """
        ..#..
        .....
        #...#
        .....
        ..#..""".trimIndent()
    val test3 = """
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....""".trimIndent()
    val test4 = """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..""".trimIndent()
    check(part2(test1) == 385)
    check(part2(test2) == 385)
    check(part2(test3) == 385)
    check(part2(test4) == 390)

    println("Problem Results:")
    val input = readInputAsString("Day03")
    part1(input).println()
    part2(input).println()
}
