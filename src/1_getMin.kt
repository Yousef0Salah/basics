fun main(){
    val numbers : IntArray  = intArrayOf(8,0,1,5)

println(getMin(numbers))
}

fun getMin(numbers: IntArray) : Int{
    var  min = numbers[0]
    for (i in numbers.indices){
        if(min>numbers[i]){
            min = numbers[i]
        }
    }
    return min
}