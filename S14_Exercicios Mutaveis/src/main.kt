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


// Função compare extensão de paint que recebe uma outra Paint
// e compara as duas devolvendo um inteiro
// Se a cor for igual as tintas são consideradas iguais e devolve zero
// Se as cores e o valor forem diferentes vai devolver:
//  - Negativo se o valor da Paint recebida for maior
//  - Positivo se o valor da Paint recebida for menor
// Se o valor for igual devolve negativo se a cor recebida for maior,
// e positivo se cor recebida for menor

fun Paint.compare(paint:Paint): Int {
//    if (this.color == paint.color)
      if (color == paint.color) return 0
      if (value != paint.value) {
          /*
        if (value < paint.value) return -1
        if (value > paint.value) return 1
           */
          /*
          if (value < paint.value) return -1
          else return 1
           */
          return  value-paint.value
      }
      if (color < paint.color) return -1
      else return 1
     // return color.ordinal - paint.color.ordinal
}

// Função extensão de Array<Paint> que recebe uma lista
// com o mesmo tamanho e que compara ambos alterando
// o valor do primeiro array pelo da lista se o valor da segunda
// for maior ou igual
// Devolve o número de paints que foram substituídas
fun Array<Paint>.replaceBetterOrEqual(paints:List<Paint>):Int{
    var counter = 0
    for (i in this.indices)
        if (this[i].compare(paints[i]) <= 0) {
            this[i] = paints[i]
            counter++
        }
    return counter
}

fun main() {
    /*
    val p1 = Paint(10, Color.MAGENTA)
    val l1 = mutableListOf(Color.RED, Color.CYAN, Color.BLUE)
    val l2: List<Color> = l1

    val ex1 = l1.map { p1.color > it }
    pt(ex1)
    pt(l1+Color.BLUE)
    pt(l1)
     */
    /*
    val p1 = Paint(10, Color.MAGENTA)
    val p2 = Paint(0, Color.MAGENTA)
    println(p1.compare(p2))
    println(p1.compare(p2.copy(color = Color.BLUE)))
    println(p1.compare(p2.copy(value= 11 ,color = Color.BLUE)))
    println(p1.compare(p2.copy(value= 10 ,color = Color.BLUE)))
    println(p1.compare(p2.copy(value= 10 ,color = Color.CYAN)))
    */
    val ar1 = arrayOf( Paint(10, Color.MAGENTA),
        Paint(3, Color.BLUE),
        Paint(0, Color.GREEN),
        Paint(7, Color.YELLOW))
    val ar2 = arrayOf( Paint(0, Color.MAGENTA),
        Paint(1, Color.RED),
        Paint(7, Color.BLUE),
        Paint(7, Color.BLUE))

    println(ar1.replaceBetterOrEqual(ar2.toList()))
    println(ar1.toList())
}



