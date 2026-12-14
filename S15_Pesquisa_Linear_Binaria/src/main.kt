

/**
 * Searches the list linearly for the specified [value] and returns the index of its first occurrence.
 *
 * @receiver The list of integers to search through.
 * @param value The integer value to find in the list.
 * @return The  index of the first occurrence of [value], or `-1` if the value is not found.
 */
fun List<Int>.searchLinear(value:Int):Int {
    for(i in indices) if (this[i] == value) return i
    return -1
}

/**
 * Searches this sorted list for the specified [value] using the binary search algorithm.
 *
 * The list must be sorted in ascending order prior to making this call; otherwise,
 * the result is undefined.
 *
 * @param value the element to search for.
 * @return the index of the search key if it is contained in the list; otherwise, `-1`.
 */
fun List<Int>.searchBinary(value:Int):Int {
    var start = 0
    var end = this.size - 1
    while (start <= end) {
        val mid = (start + end) / 2
        when {
            this[mid] > value -> end = mid -1
            this[mid] < value -> start = mid + 1
            else -> return mid
        }
    }
    return -1
}

/**
 * Recursively searches a subrange of this sorted list for the specified [value] using the binary search algorithm.
 *
 * The list must be sorted in ascending order prior to making this call; otherwise,
 * the result is undefined.
 *
 * @param value the element to search for.
 * @param start the starting index (inclusive) of the range to search. Defaults to `0`.
 * @param end the ending index (inclusive) of the range to search. Defaults to `lastIndex`.
 * @return the index of the search key if it is contained in the specified range; otherwise, `-1`.
 */
fun List<Int>.searchBinaryRecursive(value:Int, start:Int = 0, end:Int = this.lastIndex):Int {
    if(start > end) return -1
    val mid = (start + end) / 2
    return when {
        this[mid] > value -> searchBinaryRecursive(value,start, mid-1)
        this[mid] < value -> searchBinaryRecursive(value,mid + 1, end)
        else -> mid
    }
}
// Nota: é possível acrescentar a keyword "tailrec" que indica ao Kotlin que esta é uam função recursiva "à cauda"
// O que permite ao Kotlin optimizar e fazer com que não se precise de manter as outras chamadas da função na stack
// Pesquise por o que é uma recursão "á cauda" e como pode ser otimizada em kotlin para mais informação


fun main() {
    val numbers = listOf(
        328,  58,  13, 380, 141, 126, 115,  72, 378,  53, 347, 380, 457, 280,  45, 303,
        217,  17,  16,  48, 112, 120, 259, 309,  14, 288, 102, 367, 333, 360, 280, 215,
        113, 230, 302, 143, 415, 446,   4, 389, 413,  82, 358, 217, 175, 143,  80, 111,
        491, 391, 173,  53,  48, 195,  50, 184, 434, 177, 310, 136, 414,  23, 374, 236,
        275,  64, 499, 473, 194,  41, 283, 151, 425, 322, 317, 454, 442, 186, 296,  99,
        361,  36,  24, 339, 117, 396, 149,  41, 438, 120, 444,  52, 195, 143, 233, 326,
        428, 187,  84, 190, 182, 108, 344, 137, 360, 480, 350, 332,  37, 312, 326,  88,
        274, 374, 126,  84, 237, 195, 139, 474, 328, 353, 286, 113, 351, 167, 432, 394
    )

    // Search for a number in the middle (275 is at row 5, column 1 -> index 64)
    val indexFound = numbers.searchLinear(275)
    println("Found 275 at index: $indexFound") // Output: Found 275 at index: 64

    // Search for a duplicate number (380 appears at index 3 and index 11)
    val indexDuplicate = numbers.searchLinear(380)
    println("First 380 at index: $indexDuplicate") // Output: First 380 at index: 3

    // Search for a number not in the list
    val indexNotFound = numbers.searchLinear(999)
    println("Found 999 at index: $indexNotFound") // Output: Found 999 at index: -1

    val sorted = numbers.sorted()
    println("Index of 4 (first):   ${sorted.searchBinary(4)}")   // Output: 0
    println("Index of 275 (middle): ${sorted.searchBinary(275)}") // Output: 70
    println("Index of 499 (last):  ${sorted.searchBinary(499)}") // Output: 127
    println("Index of 200 (missing): ${sorted.searchBinary(200)}") // Output: -1

    println("Index of 4 (first):     ${sorted.searchBinaryRecursive(4)}")   // Output: 0
    println("Index of 275 (middle):  ${sorted.searchBinaryRecursive(275)}") // Output: 70
    println("Index of 499 (last):    ${sorted.searchBinaryRecursive(499)}") // Output: 127
    println("Index of 200 (missing): ${sorted.searchBinaryRecursive(200)}") // Output: -1
}



