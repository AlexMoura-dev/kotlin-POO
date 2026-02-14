fun main() {

//    val coins: (Int) -> String = { quantity ->
//        "$quantity quarters"
//    }
    //Or you can do this instead:
//    val coins: (Int) -> String = {
//        "$it quarters"
//    }

    val cupcake: (Int) -> String = {
        "Have a cupcake!"
    }

//    val treatTest = trickOrTreat(false, { "$it quarters" }) this can be simplified:
    val treatTest = trickOrTreat(false) { "$it quarters" }

    val trickTest = trickOrTreat(true, null)

    repeat(4) {
        treatTest()
    }
    trickTest()
}

//Aqui ele também está instanciando o extratreat
fun trickOrTreat(isTrick: Boolean, extraTreat:  ((Int) -> String)?): () -> Unit {
    if (isTrick) {
        return trick
    } else if (extraTreat != null ){
        println(extraTreat(5))
    }
    return treat
}

val trick = {
    println("No treats!")
}

val treat: () -> Unit = {
    println("Have a treat!")
}

