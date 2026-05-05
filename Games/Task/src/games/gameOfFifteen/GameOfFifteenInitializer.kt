package games.gameOfFifteen

interface GameOfFifteenInitializer {
    /*
     * Even permutation of numbers 1..15
     * used to initialized the first 15 cells on a board.
     * The last cell is empty.
     */
    val initialPermutation: Unit
}

class RandomGameInitializer : GameOfFifteenInitializer {
    /*
     * Generate a random permutation from 1 to 15.
     * `shuffled()` function might be helpful.
     * If the permutation is not even, make it even (for instance,
     * by swapping two numbers).
     */
    override val initialPermutation by lazy {
        val initialPermutation by lazy {
            val list = (1..15).toList().shuffled().toMutableList()

            // Check if the permutation is even
            if (!isEven(list)) {
                // Swap first two elements to make it even
                val tmp = list[0]
                list[0] = list[1]
                list[1] = tmp
            }
            list
        }
    }
}

