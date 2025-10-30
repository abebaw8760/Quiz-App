package com.example.quizapp

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.ImageView
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.ContextCompat
import android.widget.Button
import android.widget.Toast

class QuizQuestionActivity : AppCompatActivity(), View.OnClickListener {

    private var mCurrentPosition: Int = 1
    private var mQuestionList: ArrayList<Question>? = null
    private var mSelectedOptionPosition: Int = 0
    private var mCorrectAnswers: Int = 0
    private var mUserName: String? = null

    private lateinit var progressBar: ProgressBar
    private lateinit var tvQuestion: TextView
    private lateinit var tvProgress: TextView
    private lateinit var ivImage: ImageView
    private lateinit var tvOptionOne: TextView
    private lateinit var tvOptionTwo: TextView
    private lateinit var tvOptionThree: TextView
    private lateinit var tvOptionFour: TextView
    private lateinit var btnSubmit: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_question)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        mUserName = intent.getStringExtra(Costant.USER_NAME)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        progressBar = findViewById(R.id.progressBar)
        tvQuestion = findViewById(R.id.tv_queststion)
        tvProgress = findViewById(R.id.tv_progress)
        ivImage = findViewById(R.id.iv_image)
        tvOptionOne = findViewById(R.id.tv_option_one)
        tvOptionTwo = findViewById(R.id.tv_option_two)
        tvOptionThree = findViewById(R.id.tv_option_three)
        tvOptionFour = findViewById(R.id.tv_option_four)
        btnSubmit = findViewById(R.id.btn_submit)
        mQuestionList = Costant.getQuestion()

        setQuestion()
        tvOptionOne.setOnClickListener(this)
        tvOptionTwo.setOnClickListener(this)
        tvOptionThree.setOnClickListener(this)
        tvOptionFour.setOnClickListener(this)

        btnSubmit.setOnClickListener(this)


    }

    override fun onClick(view: View?) {

        when (view?.id) {
            R.id.tv_option_one -> selectedOptionView(tvOptionOne, 1)
            R.id.tv_option_two -> selectedOptionView(tvOptionTwo, 2)
            R.id.tv_option_three -> selectedOptionView(tvOptionThree, 3)
            R.id.tv_option_four -> selectedOptionView(tvOptionFour, 4)
            R.id.btn_submit -> {
                 if(mSelectedOptionPosition == 0){
                     mCurrentPosition++

                     when{
                         mCurrentPosition <= mQuestionList!!.size ->{
                             setQuestion()
                         }
                         else -> {
                             val intent = Intent(this,resultActivity::class.java)
                             intent.putExtra(Costant.USER_NAME,mUserName)
                             intent.putExtra(Costant.CORRECT_ANSWERS,mCorrectAnswers)
                             intent.putExtra(Costant.TOTAL_QUESTIONS,mQuestionList?.size)
                             startActivity(intent)
                             finish()

                         }
                     }
                 }else{
                     val question = mQuestionList?.get(mCurrentPosition-1)
                     if (question!!.correctAnswer != mSelectedOptionPosition){
                         answerView(mSelectedOptionPosition, R.drawable.wrong_option_border_bg)
                     }else{
                         mCorrectAnswers++
                     }

                     answerView(question.correctAnswer,R.drawable.correct_option_border_bg)

                     if(mCurrentPosition == mQuestionList!!.size){
                         btnSubmit.text = "FINISH"
                     }else{
                         btnSubmit.text = "Go To The Next Question"
                     }
                     mSelectedOptionPosition = 0
                 }
            }
        }
    }

    private fun answerView(answer: Int, drawable: Int) {
         when (answer) {
            1 -> {
                tvOptionOne.background = ContextCompat.getDrawable(
                    this, drawable
                )
            }
            2 -> {
                tvOptionTwo.background = ContextCompat.getDrawable(this, drawable)
            }
            3 -> {
                tvOptionThree.background = ContextCompat.getDrawable(this, drawable)
            }
            4 -> {
                tvOptionFour.background = ContextCompat.getDrawable(this, drawable)
            }
        }
    }

    private fun setQuestion() {

        val question = mQuestionList!![mCurrentPosition - 1]
        defualtOptionView()

        if(mCurrentPosition == mQuestionList!!.size){
            btnSubmit.text = "FINISH"
        }else{
            btnSubmit.text = "SUBMIT"
        }

        progressBar.max = mQuestionList!!.size //this line show the total question in the quiz
        progressBar.progress = mCurrentPosition
        tvProgress.text = "$mCurrentPosition / ${progressBar.max}"
        tvQuestion.text = question.question
        ivImage.setImageResource(question.image)
        val options = listOf(tvOptionOne, tvOptionTwo, tvOptionThree, tvOptionFour)
        val optionTexts = listOf(question.optionOne, question.optionTwo, question.optionThree, question.optionFour)

        options.zip(optionTexts).forEach { (textView, text) ->
            textView.text = text
        }

    }

    private fun defualtOptionView() {
        val options = ArrayList<TextView>()
        options.add(0, tvOptionOne)
        options.add(1, tvOptionTwo)
        options.add(2, tvOptionThree)
        options.add(3, tvOptionFour)

        for (option in options) {
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(
                this,
                R.drawable.default_color_background
            )
        }
    }

    private fun selectedOptionView(tv: TextView, selectOptionNum: Int) {
        defualtOptionView()
        mSelectedOptionPosition = selectOptionNum
        tv.setTextColor(Color.parseColor("#363A43"))
        tv.setTypeface(tv.typeface, Typeface.BOLD)
        tv.background = ContextCompat.getDrawable(
            this, R.drawable.selector_color_background
        )
    }
}