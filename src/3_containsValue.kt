fun main(){
    val numbers : IntArray = intArrayOf(8, 0, 1, 5)
    println("Enter number :")
    val num : Int = readln().toInt()
    val answer : String = if(containsValue(numbers,num) )"Yes" else "No"
    println(answer)
}

fun containsValue(numbers : IntArray , targetNum : Int): Boolean{
    var isContain : Boolean = false
    for (i in numbers.indices){
        if (targetNum == numbers[i]){
            isContain = true
            break
        }
    }
    return isContain
}