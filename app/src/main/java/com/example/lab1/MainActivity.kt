package com.example.lab1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var (sentence1, sentence2) = fillSentences()
        var result: String? = null

        val editText1 = findViewById<EditText>(R.id.editText1)
        editText1.setText(sentence1)
        val editText2 = findViewById<EditText>(R.id.editText2)
        editText2.setText(sentence2)

        val button = findViewById<Button>(R.id.findButton)
        button.setOnClickListener {
            sentence1 = editText1.text.toString()
            sentence2 = editText2.text.toString()
            val textView = findViewById<TextView>(R.id.textView)
            result = longestCommonWord(sentence1, sentence2)
            textView.setText(result)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}