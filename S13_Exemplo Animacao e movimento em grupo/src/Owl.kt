import pt.isel.canvas.Canvas

private const val OWL_SIDE_ORIGINAL = 16
private const val OWL_SIDE = 64
private const val OWL_NUM_ANIM = 4
enum class OwlState {IDLE, FRONT, BACK}


data class Owl(val x: Int, val y: Int,
               val velocity: Int,
               val sprite: Int = 0,
               val state: OwlState=OwlState.FRONT)

fun Owl.move(): Owl =
    if (state != OwlState.IDLE)
        copy(x=x+velocity,
            sprite=if (sprite>=(OWL_NUM_ANIM-1)) 0
            else sprite+1)
    else this

fun Owl.turnAround(): Owl =
    if (state != OwlState.IDLE)
        copy(state=listOf(OwlState.FRONT,OwlState.BACK).random())
    else this

fun Owl.invalidMove(limit: Int): Boolean {
    return (x-OWL_SIDE/2 < 0) ||
            (x+OWL_SIDE/2 > limit)
}
fun Owl.turn(): Owl =
    copy(velocity=-velocity)

fun Canvas.draw(owl:Owl) {
    val x=owl.x-OWL_SIDE/2
    val y=owl.y-OWL_SIDE/2
    val sx=owl.sprite * OWL_SIDE_ORIGINAL
    val sy= owl.state.ordinal * OWL_SIDE_ORIGINAL
    val imgstr = "$sx,$sy,$OWL_SIDE_ORIGINAL,$OWL_SIDE_ORIGINAL"
    drawImage("owl|$imgstr",x,y,
        OWL_SIDE, OWL_SIDE)
}