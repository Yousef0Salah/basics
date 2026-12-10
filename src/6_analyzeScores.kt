fun main(){
    val numbers : IntArray = intArrayOf(8, 5, 1, 3)
    analyzeScores(numbers)
}

fun analyzeScores(numbers : IntArray){
    val avg : Double = getAverage(numbers)
    var above : Int = 0
    var below : Int = 0
    var equal : Int = 0
    for (i in numbers.indices){
        when{
            numbers[i]>avg-> above++
            numbers[i]<avg-> below++
            else -> equal++
        }
    }
    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun getAverage(numbers : IntArray) : Double{
    var  sum : Double = 0.0
    for (i in numbers.indices){
        sum += numbers[i]
    }
    return  sum/numbers.size
}