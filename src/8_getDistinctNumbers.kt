fun main(){
    val numbers : IntArray = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(numbers)

}

fun getDistinctNumbers(numbers : IntArray){
    val distinctNum  = mutableListOf<Int>()
    for (i in numbers.indices){
        if(!distinctNum.contains(numbers[i])){
            distinctNum.add(numbers[i])
        }

    }
    println("The number of distinct numbers is ${distinctNum.size}")
    println("The distinct numbers are: ${distinctNum.joinToString(separator = " ")}")
}