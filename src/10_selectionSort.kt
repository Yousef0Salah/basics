
fun  main(){
    val numbers : IntArray = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(numbers)
    println(numbers.joinToString(", "))

}

fun selectionSort(numbers : IntArray) {
    val n = numbers.size
    for (i in 0 until   n-1){
    var minIndex : Int = i
        for (j in i+1 until  n){
            if (numbers[minIndex]>numbers[j]){

                minIndex =j

            }
        }
        val temp = numbers[minIndex]
        numbers[minIndex]= numbers[i]
        numbers[i]= temp



    }



}