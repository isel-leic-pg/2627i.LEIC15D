import pt.isel.canvas.*

private const val SPEED = 100

fun main() {
        onStart {
            var game = newGame()
            game.area.onTimeProgress(SPEED) {
                game=game.moveFlock()
                game.area.erase()
                game.draw()
            }

        }
        onFinish {  }

}
