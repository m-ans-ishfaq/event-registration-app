// app/src/main/java/com/example/eventmanagement/ConfirmationActivity.kt
package com.example.eventmanagement

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val tvDetails = findViewById<TextView>(R.id.tvDetails)
        val ivResult = findViewById<ImageView>(R.id.ivResult)

        val info = """
            Full Name: ${intent.getStringExtra("name")}
            Phone: ${intent.getStringExtra("phone")}
            Email: ${intent.getStringExtra("email")}
            Event Type: ${intent.getStringExtra("type")}
            Event Date: ${intent.getStringExtra("date")}
            Gender: ${intent.getStringExtra("gender")}
        """.trimIndent()

        ivResult.setImageResource(android.R.drawable.ic_menu_gallery)
        tvDetails.text = info
    }
}