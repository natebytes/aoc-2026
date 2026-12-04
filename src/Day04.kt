fun main() {

    fun solve(barcode: String): Int {
        var pattern = charArrayOf('?')
        //When we reach the max, that's the best pattern we can possibly get
        loop@ while (pattern.size < barcode.length) {
            for (index in barcode.indices) {
                val color = barcode[index]
                val patternIndex = index % pattern.size
                val patternColor = pattern[patternIndex]
                when {
                    //Happy case
                    color == '?' || color == patternColor -> continue
                    //If we discover a color & we already have a ? stored there, we now change it to be the required color
                    patternColor == '?' -> pattern[patternIndex] = color

                    //Otherwise we need to expand our pattern by 1 & continue the process
                    else -> {
                        pattern = CharArray(pattern.size + 1) { '?' }
                        pattern[index % pattern.size] = color
                        continue@loop
                    }
                }
            }
            return pattern.size
        }
        return barcode.length
    }


    fun part1(input: List<String>): Int {
        return input.sumOf(::solve)
    }


    fun part2(input: String): Int {
        return input.replace("\n", "").let(::solve)
    }

    val testInput1 =
        listOf("rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???")

    check(part1(testInput1) == 16)

    val testInput2 = """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
    """.trimIndent()
    check(part2(testInput2) == 16)

    val input = readInputAsString("Day04")
    part1(input.lines()).println()
    part2(input).println()
}




//Some notes i took while working it out, but moved to the bottom so they don't crowd out
//To help future me :)
//Min repeating sequence

//You start by looping through the string
//0 case, you just accept it (worry about ? later)
//Now test, does the combined string match the current pattern?
// If yes we ?
// If no we take it into the pattern, but what about if we have 'brgbv' where we say b fits in the pattern and now encounter v
//Hmm maybe instead we build up our pattern from the bottom
// Test 'b' only, it fails
//test 'br' only it fails
// and so on, till the answer for this one is 5
//how about a nice case 'brgbrg'
//we succeed on pattern 3
//But how do we make the search better?
// if the index of the failure point is < the test string's length before the end, then the best string is the entire one? Not true when considering ?
//My thoughts out loud above, below will be the implementation plan


//we take a letter, then test it's index+1 if it fits in the pattern. If not, we add it to the pattern.
//If the length of the pattern is < index when I do this, I need to fill in those parts of the pattern between the new value and that one

//What to do about question marks
//When the pattern starts as a question mark, it's value will always become the first actual letter I encounter I think? Nope.


//Maybe there are special cases to handle question marks
//* I probably need to track if something is a ? when testing my patterns
//Look at how many characters are between the previous question mark and the last successful pattern.
//When question marks are at start before you encounter any letters
//"greedy begin maybe, go over this again"

//When question marks are in the middle:
//There's something here about I had 1 question mark, so I could put anything there and push it in front of the current pattern and it worked.
// I think we do something like that and begin to re-test? Maybe we don't even need to re-test, it's likely just about the length of the pattern?

//Yep it's to do with the modulo, my current pattern % my index gives me the minimum new pattern needed.
//Your pattern must be:
//index 0 = 0
//
//When you hit the new one, you build the pattern again
// When you hit v you say 1 (pattern) % 3 (index) = 2 (new pattern)
//o??v???y
// My first character must be o
// My second character can be ?
// My third character can be ?
// My fourth character must be v,
// So the pattern is ov
// Now I stop at y
// 2 % 7 = 5
// First character must be o
// Second character can be ?
// Third character can be ?
// Fourth character must be v, so I put it down next in the pattern
// 5th can be anything
// 6th can be anything
// 7th must be y, so I put down in the pattern
// If my pattern is not full, I repeat my old pattern?

//When I finda  pattern is it always the previous pattern + new??? No there's something about making sure it repeats correctly
//??bg?v??
// I hit b, it's my first one so my pattern is now 'b'
// I hit b, 1 % 3 = 2
// First char can be anything, second can also be anything
// third must be b so I put it down, 4th must be g so I put it down.
// I hit v, 2 % 5 = 3
// I test, first can be anything, second can be anything, third must be b, fourth must be g, fith can be anything sixth must be v
// But v doesn't fit here. So I have to expand my window

//***** New idea odds & evens *****
//Can I build an odd pattern and an even pattern?
// ?b??
//?gv?
//Then when I build the final pattern, I go back to front to consolidate? Probably until the first fixed value because that's the minimum repeat
//?b?? -> ?b? -> ?b -> bb
//?gv? -> ?gv -> vg
//bvbg
//o??v???y
//o???
//?v?y
//ov


//When I hit the v, I'm at index 4, I have 2 question marks so my pattern can now be ov.
//If I only have 1 questionmark, my pattern must now be o?v (where ? is anything and it's valid) at least until I find a new thing
//So with pattern ov, I move forward until I hit y, I'm at index 8. So now maybe my minimum pattern is 3 % 8 = 5. But how do I build the pattern?
//

//when questions mark are at the end, you can ignore them, they will fit any pattern you have.
// But you need to make sure that it's not a question marks in the middle situation.