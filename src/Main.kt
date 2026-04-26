import kotlin.random.Random

fun main() {
    val list = generateList(12)
    val value = 5

    printList(list)
    println("Position de $value : ${search(list, value)}")
}



fun generateList(n: Int): List<Int> {
    return List(n) { Random.nextInt(0, 10) }
}

fun printList(list: List<Int>) {
    println(list.joinToString(", "))
}



