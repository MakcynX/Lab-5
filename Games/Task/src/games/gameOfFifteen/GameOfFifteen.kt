package games.gameOfFifteen

import board.Direction
import board.GameBoard
import board.createGameBoard
import games.game.Game

/*
 * Implement the Game of Fifteen (https://en.wikipedia.org/wiki/15_puzzle).
 * When you finish, you can play the game by executing 'PlayGameOfFifteen'.
 */
fun newGameOfFifteen(initializer: GameOfFifteenInitializer = RandomGameInitializer()): Game
    class GameOfFifteen(val initializer: GameOfFifteenInitializer) : Game {
    private val board = createGameBoard<Int?>(4)

    override fun initialize() {
        val values = initializer.initialPermutation
        var k = 0
        for (i in 1..4) {
            for (j in 1..4) {
                board[board.getCell(i, j)] = if (k < values.size) values[k++] else null
            }
        }
    }

    override fun canMove(): Boolean = true // У 15-puzzle завжди можна кудись посунутись, поки є пусте місце

    override fun move(direction: Direction) {
        val emptyCell = board.find { it == null }!!
        val neighbor = with(board) { emptyCell.getNeighbour(direction.reversed()) }

        if (neighbor != null) {
            board[emptyCell] = board[neighbor]
            board[neighbor] = null
        }
    }
    override fun hasWon(): Boolean {
        val values = board.getAllCells().map { board[it] }
        if (values.last() != null) return false
        val first15 = values.take(15).filterNotNull()
        return first15 == (1..15).toList()
    }
}

