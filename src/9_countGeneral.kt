fun main(){
    val numbers : IntArray = intArrayOf(1, 2, 3, 1,3,6)
    countGeneralWithMap(numbers)
}

//================with list===========
fun countGeneral(numbers: IntArray){
    val distinctNum  = mutableListOf<Int>()
    val freq = mutableListOf<Int>()
    for (i in numbers.indices){
        val index = distinctNum.indexOf(numbers[i])
        if(!distinctNum.contains(numbers[i])) {
            distinctNum.add(numbers[i])
            freq.add(1)
        }else{
            freq.set(index,freq[index]+1)
        }

    }

    for (i in distinctNum.indices){
        println("${distinctNum[i]}->${freq[i]}")
    }
}

//===============with map=============
fun countGeneralWithMap(numbers: IntArray){
    val distinctNum  = mutableMapOf<Int,Int>()
    val freq = mutableListOf<Int>()
    for (i in numbers.indices){

        if(!distinctNum.containsKey(numbers[i])) {
            distinctNum.set(key = numbers[i], value = 1)

        }else{
            val newValue = distinctNum[numbers[i]]!!+1
            distinctNum.set(key = numbers[i], value = newValue)
        }

    }

   distinctNum.forEach { k, v ->
       println("$k -> $v")
   }
}
