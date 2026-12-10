enum class Color {RED, GREEN,BLUE,
                  MAGENTA, YELLOW, CYAN}
data class Paint (val value: Int, val color: Color)

fun pt(value: Any){
    println(value.toString()+" : "+value::class.simpleName)
}

// Faça a função mix que é uma função extensão de Paint
// Recebe outra Paint e mistura
// Se as cores forem igauis devolve uma paint
// Dessa cor com a soma dos values
// Senão o valor é o máximo dos values e a cor será
//  RED com BLUE ou BLUE com RED -> MAGENTA
//  RED com GREEN ou GREEN com RED -> YELLOW
//  BLUE com GREEN ou GREEN com BLUE -> CYAN
// Todas as outras misturas mantém a cor original

fun Paint.mix(paint:Paint): Paint {
    if (color == paint.color )
        return copy(value= value+paint.value)
    val max = if (value > paint.value) value
                else paint.value
    val color = when {
        (color == Color.BLUE && paint.color == Color.RED) ||
                (color == Color.RED && paint.color == Color.BLUE)  -> Color.MAGENTA
        (color == Color.GREEN && paint.color == Color.RED) ||
                (color == Color.RED && paint.color == Color.GREEN)  -> Color.YELLOW
        (color == Color.BLUE && paint.color == Color.GREEN) ||
                (color == Color.GREEN && paint.color == Color.BLUE)  -> Color.CYAN
        else -> color
    }
    return Paint(max, color)
}

// Faça a função extensão de Array<Paint> mixAll que recebe uma Paint
// e se o valor dessa paint recebida for maior que a do array
// Substitui o valor no array pela mistura das duas tintas
// Senão mantém o valor (fazer isto para todas as posições do array)

fun Array<Paint>.mixAll (paint:Paint): Unit {
    for(i in this.indices)
        if (paint.value > this[i].value)
            this[i] = this[i].mix(paint)
}

fun main() {
    val p1 = Paint(10, Color.MAGENTA)
    val l1 = mutableListOf(Color.RED, Color.CYAN, Color.BLUE)
    val l2: List<Color> = l1

    val ex1 = l1.map { p1.color > it }
    pt(ex1)
    pt(l1+Color.BLUE)
    pt(l1)
}


