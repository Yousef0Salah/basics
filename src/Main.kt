//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val price: Double = 12.5
    val quantity: Int = 3
    println(price * quantity)

    var middleName: String? = null
    println(middleName?.length ?: "No Middle Name!")
    println("abc".toIntOrNull())
    val big: Long = quantity.toLong()
    println(big)

}