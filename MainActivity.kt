package com.example.timepicker

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val timePickerButton = findViewById<Button>(R.id.timePickerButton)
        timePickerButton.setOnClickListener {
            val timePickerDialog = TimePickerDialog(
                this,
                { _, hourOfDay, minute ->
                    timePickerButton.text = "Le temps sélectionné est : $hourOfDay:$minute"
                },
                12,
                0,
                true
            )
            timePickerDialog.show()
        }

        val datePickerButton = findViewById<Button>(R.id.datePickerButton)
        datePickerButton.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    Toast.makeText(
                        this,
                        "Date sélectionnée : $dayOfMonth/${month + 1}/$year",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                2025,
                10,
                16
            )
            datePickerDialog.show()
        }
    }
}
