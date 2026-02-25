package com.example.exercise_02a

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val n1 = findViewById<EditText>(R.id.num1)
        val n2 = findViewById<EditText>(R.id.num2)
        val res = findViewById<TextView>(R.id.res)
        val add = findViewById<Button>(R.id.add)
        val sub = findViewById<Button>(R.id.sub)
        val mul = findViewById<Button>(R.id.mul)
        val div = findViewById<Button>(R.id.div)
        val rem = findViewById<Button>(R.id.rem)

        add.setOnClickListener {
            val a = n1.text.toString().toDouble()
            val b = n2.text.toString().toDouble()
            res.text = (a + b).toString()
        }

        sub.setOnClickListener {
            val a = n1.text.toString().toDouble()
            val b = n2.text.toString().toDouble()
            res.text = (a - b).toString()
        }

        mul.setOnClickListener {
            val a = n1.text.toString().toDouble()
            val b = n2.text.toString().toDouble()
            res.text = (a * b).toString()
        }

        div.setOnClickListener {
            val a = n1.text.toString().toDouble()
            val b = n2.text.toString().toDouble()
            res.text = (a / b).toString()
        }

        rem.setOnClickListener {
            val a = n1.text.toString().toDouble()
            val b = n2.text.toString().toDouble()
            res.text = (a % b).toString()
        }

    }
}