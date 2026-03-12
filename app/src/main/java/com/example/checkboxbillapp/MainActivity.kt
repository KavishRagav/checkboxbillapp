package com.example.checkboxbillapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pizza = findViewById<CheckBox>(R.id.checkPizza)
        val burger = findViewById<CheckBox>(R.id.checkBurger)
        val coffee = findViewById<CheckBox>(R.id.checkCoffee)
        val button = findViewById<Button>(R.id.btnCalculate)

        button.setOnClickListener {

            var totalAmount = 0

            if (pizza.isChecked) {
                totalAmount += 150
            }

            if (burger.isChecked) {
                totalAmount += 120
            }

            if (coffee.isChecked) {
                totalAmount += 80
            }

            Toast.makeText(this, "Total Bill = ₹$totalAmount", Toast.LENGTH_LONG).show()
        }
    }
}