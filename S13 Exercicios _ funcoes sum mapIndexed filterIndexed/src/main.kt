
fun List<Int>.mySum():Int{
    var sum = 0
    for(num in this) sum+= num
    return sum
}

fun List<Int>.myMapIndexed( func: (Int,Int)->Int):List<Int> {
    var res:List<Int> = listOf()
    for (i in this.indices)
        res += func(i,this[i])
    return res
}
// Versão com buildlist: Usa internamente listas mutáveis e
// neste caso é mais eficiente (mas equivalente para efeitos desta UC em que nos focamos mais no resultado)
fun List<Int>.myMapIndexed2( func: (Int,Int)->Int):List<Int> {
    val list = this
   return buildList{
       for (i in list.indices)
           add(func(i,list[i]))
   }
}

fun List<Int>.myFilterIndexed(func: (Int,Int)->Boolean):List<Int> {
    var res: List<Int> = listOf()
    for (i in this.indices)
        if (func(i,this[i])) res+= this[i]
    return res
}

fun List<Int>.myFilterIndexed2(func: (Int,Int)->Boolean):List<Int> {
    val list = this
    return buildList {
        for (i in list.indices)
            if (func(i, list[i])) add(list[i])
    }
}



fun main() {
    var l1 = listOf(1,2,3,4,5)
    println(l1.sum())
    println(l1.mySum())
    println(l1.mapIndexed { index, value ->
        if (index > 0) value + l1[index-1]
        else value
    })
    println(l1.myMapIndexed { index, value ->
        if (index > 0) value + l1[index-1]
        else value
    })
    println(l1.myMapIndexed2 { index, value ->
        if (index > 0) value + l1[index-1]
        else value
    })
    println(l1.filterIndexed{ index, value->
        index % 2 == 0
    })
    println(l1.myFilterIndexed{ index, value->
        index % 2 == 0
    })
    println(l1.myFilterIndexed2{ index, value->
        index % 2 == 0
    })
}
