# Q2 — Alarm Reminder (AlarmManager + Intent)

## CSE 225: Developing Android Apps — CA1

### Features
- Set reminder message + pick time via TimePickerDialog
- AlarmManager.setExactAndAllowWhileIdle() for precise scheduling
- BroadcastReceiver fires alarm → opens ReminderActivity via PendingIntent

### Permissions
- SCHEDULE_EXACT_ALARM (Android 12+: enable in Settings → Apps → Alarms & Reminders)

### How to Run
1. Open Android Studio → File → Open → this folder
2. Gradle sync → Run ▶
3. Enter message, pick time, tap "Set Alarm"

### Package
`com.example.reminderalarm`
