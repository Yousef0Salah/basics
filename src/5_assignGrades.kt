fun main(){
    val numbers : IntArray = intArrayOf(40,55,70,58)
    assignGrades(numbers)
}

fun assignGrades(scores : IntArray){
    val  bestScore : Int = scores.max()

    for (i in scores.indices){
        val id : Int = i+1
        if (bestScore-10 <= scores[i]){
            println("Student $id score is ${scores[i]} and grade is A")
        }else if(bestScore-20 <= scores[i]){
            println("Student $id score is ${scores[i]} and grade is B")
        }else if(bestScore-30 <= scores[i]){
            println("Student $id score is ${scores[i]} and grade is C")
        }else if(bestScore-40 <= scores[i]){
            println("Student $id score is ${scores[i]} and grade is D")
        }else{
            println("Student $id score is ${scores[i]} and grade is F")
        }

    }

}

