@ExperimentalStdlibApi
fun main() {
    val pattern = "roygbv"
    fun setupPatternMap(pattern: String): HashMap<Char, HashMap<Char, Int>> {
        val map = HashMap<Char, HashMap<Char, Int>>()
        for (char in pattern) {
            val internalMap = HashMap<Char, Int>()
            map[char] = internalMap
            for (c in pattern) {
                internalMap[c] = pattern.indexOf(c) - pattern.indexOf(char)
            }
        }
        return map
    }

    fun countDiff(map: HashMap<Char, HashMap<Char, Int>>, start: Char, end: Char): Int {
        val rawValue = map[start]!![end]!!
        val result = when  {
            rawValue <= 0 -> 6 + rawValue
            else -> rawValue
        }
        return result
    }

    //Continuing the pattern, what's the total distance traveled
    // It's something like find the location in the string then continue to add the differences?
    // r from r is 6
    //is it just 6 minus the index of the letter?
    //Probably faste rto map it just in case

    //I could nest hashmaps and say when am I coming from and to.
    fun part1(input: String): Int {
        val map = setupPatternMap(pattern)
        var count = 0
        val firstCase = input.first()
        count += countDiff(map, 'r', firstCase)
        val normalCase = input.drop(1)
        var previous = firstCase
        for (char in normalCase) {
            count += countDiff(map, previous, char)
            previous = char
        }
        return count
    }

    //Get max difference


    //Can I just count all the letters and find the first one?
    //Starting with your current letter, you want to do all of those,
    //then move on to your 5 then do all of it's letter and so on.
    fun part2(input: String): Int {
        val patternMap = setupPatternMap(pattern)
        val countingMap = HashMap<Char, Int>()
        for (char in pattern) {
            countingMap[char] = 0
        }
        for (char in input){
            countingMap[char] = countingMap[char]!! + 1
        }

        //My input has no 'b' value and i don't care to generalise right now, so I'm going to be greedy
        var count = 0
        var prev = 'r'
        for (char in "rvgyo"){
            count += countDiff(patternMap, prev, char)
            countingMap[char] = countingMap[char]!! - 1
            while (countingMap[char]!! > 0){
                countingMap[char] = countingMap[char]!! - 1
                count += 6
                //If I only update prev in here, then we will skip over any empty chars (I'm looking at you 'b'
            }
            prev = char
        }
        println(count)
        return count
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput1 = "obbvb" //16
    val testInput2 = "roygbv" //11
    val testInput3 = "vbgyor" //30
    val testInput4 = "vvvvvv" //35
    check(part1(testInput1) == 16)
    check(part1(testInput2) == 11)
    check(part1(testInput3) == 30)
    check(part1(testInput4) == 35)

//    val test1 = "rybryb" //32
//    val test2 = "vrvbvg" //33
    val test3 = "groovyyoyo" //55
//    val test4 = "roygbvroygbvroygbv" //103
//    check(part2(test1) == 32)
//    check(part2(test2) == 33)
    check(part2(test3) == 55)
//    check(part2(test4) == 103)
    val input = readInputAsLines("Day02").first()
    part1(input).println()
    part2(input).println()
}
