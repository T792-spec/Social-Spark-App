package com.example.socialspark

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         val  findViewById<EditText>(R.id.timeInput)
         val resultText = findViewById<textview>(R.id.resultText)
         val suggestionButton = findViewById<Button>(R.id.suggestion)
         val  resetButton = findViewById<Button>(R.id.resetButton)

    } suggestion.setOnclick
    var time = "timeInput.text"
    if time = "empty"
    printIn(please enter a time of a day to get spark)
     else if
     var  time = "morning"
       printIn ( Send a Good morning text to a family member)
    }
  Else if
    var time ="mid-morning"
        printIn( reach out to a collegue with a quick thank you)
   }
    Else if
        var time = "afternoon"
        printIn(share a funny meme or interesting link to a friend)
    }
     Else if
            var time = "Afternoon snack time"
            printIn (send quick thinking of you message)


        else if
            var time ="dinner"
            printIn(call a friend or relative for 5 minus catchup)
        Else if
            var time ="night"
           printIn("Leave a thoughful comment on friend's post")
   }




















