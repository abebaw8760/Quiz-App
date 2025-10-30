package com.example.quizapp

object Costant{
    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val CORRECT_ANSWERS: String = "correct_answers"

    fun getQuestion(): ArrayList<Question>{
        val questionList = ArrayList<Question>()


        val que1 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_argentina,
            "Argentina",
            "Australia",
            "Koria",
            "Austria",
            1
        )
        questionList.add(que1)

        val que2 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_ethiopia,
            "Argentina",
            "Australia",
            "Ethiopia",
            "Austria",
            3
        )
        questionList.add(que2)

        val que3 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_brazil,
            "Kenya",
            "Brazil",
            "Ethiopia",
            "Sudan",
            2
        )
        questionList.add(que3)

        val que4 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_fiji,
            "Moroco",
            "Somalia",
            "Angola",
            "Figi",
            4
        )
        questionList.add(que4)

        val que5 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_belgium,
            "Belgium",
            "Australia",
            "Canada",
            "Austria",
            1
        )
        questionList.add(que5)

        val que6 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_eritrea,
            "Uganada",
            "Eritrea",
            "England",
            "Austria",
            2
        )
        questionList.add(que6)

        val que7 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_india,
            "Cameron",
            "Egypt",
            "India",
            "Argentina",
            3
        )
        questionList.add(que7)

        val que8 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_israel,
            "Ethiopia",
            "Israel",
            "Angola",
            "Germany",
            2
        )
        questionList.add(que8)

        val que9 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_germany,
            "Argentina",
            "Germany",
            "India",
            "Italy",
            2
        )
        questionList.add(que9)

        val que10 = Question(1,"Which country does this flag belong to?",
            R.drawable.flag_of_australia,
            "America",
            "Argentina",
            "Ethiopia",
            "Australia",
            4
        )
        questionList.add(que10)


        return questionList
    }
}