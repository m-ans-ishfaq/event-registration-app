// app/src/main/java/com/example/eventmanagement/RegistrationActivity.kt
package com.example.eventmanagement

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class RegistrationActivity : AppCompatActivity() {

    private var selectedDate: String = ""
    private var imageSelected: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spEventType = findViewById<Spinner>(R.id.spEventType)
        val btnDate = findViewById<Button>(R.id.btnDate)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbTerms = findViewById<CheckBox>(R.id.cbTerms)
        val btnUpload = findViewById<Button>(R.id.btnUpload)
        val ivPreview = findViewById<ImageView>(R.id.ivPreview)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // Setup Spinner
        val options = arrayOf("Seminar", "Workshop", "Conference", "Webinar", "Cultural Event")
        spEventType.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, options)

        // Date Picker logic
        btnDate.setOnClickListener {
            val c = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                selectedDate = "$day/${month + 1}/$year"
                btnDate.text = selectedDate
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Refactored Image selection with multiple options
        btnUpload.setOnClickListener {
            val items = arrayOf("Take Photo", "Choose from Gallery", "Cancel")
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Upload Image")
            builder.setItems(items) { dialog, which ->
                when (which) {
                    0 -> {
                        // Take Photo logic (Mock)
                        ivPreview.setImageResource(android.R.drawable.ic_menu_camera)
                        imageSelected = true
                        Toast.makeText(this, "Camera selected", Toast.LENGTH_SHORT).show()
                    }
                    1 -> {
                        // Gallery logic (Mock)
                        ivPreview.setImageResource(android.R.drawable.ic_menu_gallery)
                        imageSelected = true
                        Toast.makeText(this, "Gallery selected", Toast.LENGTH_SHORT).show()
                    }
                    2 -> {
                        dialog.dismiss()
                    }
                }
            }
            builder.show()
        }

        // Submit logic
        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val email = etEmail.text.toString()
            val genderId = rgGender.checkedRadioButtonId
            
            if (name.isEmpty()) {
                etName.error = "Name is required"
            } else if (phone.length < 10) {
                etPhone.error = "Enter valid phone"
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Enter valid email"
            } else if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select a date", Toast.LENGTH_SHORT).show()
            } else if (genderId == -1) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            } else if (!imageSelected) {
                Toast.makeText(this, "Please upload an image", Toast.LENGTH_SHORT).show()
            } else if (!cbTerms.isChecked) {
                Toast.makeText(this, "Accept terms to continue", Toast.LENGTH_SHORT).show()
            } else {
                val gender = findViewById<RadioButton>(genderId).text.toString()
                AlertDialog.Builder(this)
                    .setTitle("Confirm Registration")
                    .setMessage("Do you want to submit these details?")
                    .setPositiveButton("Yes") { _, _ ->
                        val intent = Intent(this, ConfirmationActivity::class.java).apply {
                            putExtra("name", name)
                            putExtra("phone", phone)
                            putExtra("email", email)
                            putExtra("type", spEventType.selectedItem.toString())
                            putExtra("date", selectedDate)
                            putExtra("gender", gender)
                        }
                        startActivity(intent)
                    }
                    .setNegativeButton("No", null)
                    .show()
            }
        }
    }
}