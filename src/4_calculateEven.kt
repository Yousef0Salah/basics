fun main(){
    val numbers : IntArray = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(numbers))

}

fun calculateEven(number: IntArray) : Int{
    var sum : Int = 0
    for (i in number.indices){
        if (number[i]%2==0){

            sum += number[i]
        }
    }
    return  sum
}