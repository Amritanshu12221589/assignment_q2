package com.example.reminderalarm

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReminderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reminder)

        val message = intent.getStringExtra("REMINDER_MESSAGE") ?: "You have a reminder!"

        findViewById<TextView>(R.id.tvReminderMessage).text = message

        findViewById<Button>(R.id.btnDismiss).setOnClickListener {
            finish()
        }
    }
}
