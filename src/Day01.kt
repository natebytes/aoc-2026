@ExperimentalStdlibApi
fun main() {
    //Three most common IDs and multiply htem
    fun part1(input: List<String>): Int {
        val map = HashMap<Int, Int>()
        for (id in input) {
            map[id.toInt()] = map.getOrPutIfMissing(id.toInt(), { 0 }).plus(1)
        }
        val sortedKeys = map.keys.sortedByDescending { map.getValue(it) }
        return sortedKeys[0] * sortedKeys[1] * sortedKeys[2]
    }

    fun part2(input: List<String>): Int {
        return input.size
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
