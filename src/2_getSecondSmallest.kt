fun main(){
    val numbers : IntArray = intArrayOf(1,9,0,5,4,2)

    println(getSecondMin(numbers))

}

fun getSecondMin(numbers: IntArray) : Int{
    var  min = numbers[0]
    var secondMin = numbers[1]
    for (i in numbers.indices){
        if(min>numbers[i]){
            secondMin = min
            min = numbers[i]

        }else if(secondMin> numbers[i] && min < numbers[i]){
            secondMin = numbers[i]
        }
    }
    return secondMin
}