import pt.isel.canvas.*

private const val SIZEX = 1000
private const val SIZEY = 800
private const val MARGIN = 96
private const val INIY = 100
private const val FLOCK_SIDE = 3
private const val FLOCK_VELOCITY = 15
private const val BACKGROUND = WHITE

data class Game(val owls: List<Owl>,
              //  val perch: Perch,
        val area: Canvas)

fun newGame():Game {
    var owls:List<Owl> = listOf()
    for (x in 0..< FLOCK_SIDE)
        for (y in 0..< FLOCK_SIDE){
            owls += Owl(MARGIN*(x+1), INIY+y*MARGIN,
                FLOCK_VELOCITY)
        }
    return Game(owls, Canvas(SIZEX,
        SIZEY, BACKGROUND))
}

fun Game.moveFlock():Game {
    //if (owls.any{ it.invalidMove(SIZEX)})
    var newOwls = owls
    var invalidMove = false
    for (owl in owls)
        if (owl.invalidMove(SIZEX))
            invalidMove = true
    if (invalidMove) newOwls = newOwls.map{ it.turn() }
    newOwls = newOwls.map{ it.move() }
    return copy(owls = newOwls)
}

fun Game.draw() {
    owls.forEach { area.draw(it) }
}