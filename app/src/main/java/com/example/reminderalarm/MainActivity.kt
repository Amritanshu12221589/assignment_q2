package com.example.reminderalarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private var selectedHour = -1
    private var selectedMinute = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMessage = findViewById<TextInputEditText>(R.id.etMessage)
        val btnPickTime = findViewById<Button>(R.id.btnPickTime)
        val tvSelectedTime = findViewById<TextView>(R.id.tvSelectedTime)
        val btnSetAlarm = findViewById<Button>(R.id.btnSetAlarm)

        btnPickTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(this, { _, h, m ->
                selectedHour = h
                selectedMinute = m
                val amPm = if (h < 12) "AM" else "PM"
                val displayHour = if (h == 0) 12 else if (h > 12) h - 12 else h
                tvSelectedTime.text = "Selected Time: %02d:%02d %s".format(displayHour, m, amPm)
            }, hour, minute, false).show()
        }

        btnSetAlarm.setOnClickListener {
            val message = etMessage.text.toString().trim()

            if (message.isEmpty()) {
                Toast.makeText(this, "Please enter a reminder message!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedHour == -1) {
                Toast.makeText(this, "Please pick a time first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            scheduleAlarm(message, selectedHour, selectedMinute)
        }
    }

    private fun scheduleAlarm(message: String, hour: Int, minute: Int) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(this, AlarmReceiver::class.java).apply {
            putExtra("REMINDER_MESSAGE", message)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            }

            val amPm = if (hour < 12) "AM" else "PM"
            val displayHour = if (hour == 0) 12 else if (hour > 12) hour - 12 else hour
            Toast.makeText(
                this,
                "Alarm set for %02d:%02d %s".format(displayHour, minute, amPm),
                Toast.LENGTH_LONG
            ).show()

        } catch (e: SecurityException) {
            Toast.makeText(this, "Permission denied: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}
