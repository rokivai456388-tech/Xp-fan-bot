package com.bm.topfan

import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.os.Handler
import android.os.Looper

class ReminderService : Service() {
    private val handler = Handler(Looper.getMainLooper())
    private var minutes = 0
    private var every = 10
    private val tick = object : Runnable {
        override fun run() {
            minutes++
            if (minutes % every == 0) notifyUser("লাইভ XP চেক করুন", "YouTube-এ XP Claim অপশন থাকলে নিজে Claim করুন।")
            handler.postDelayed(this, 60_000L)
        }
    }
    override fun onCreate() {
        super.onCreate()
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(NotificationChannel("bm_xp", "BM XP reminders", NotificationManager.IMPORTANCE_DEFAULT))
        }
        startForeground(1, notification("XP রিমাইন্ডার চালু", "প্রতি ১০ মিনিটে মনে করিয়ে দেওয়া হবে।"))
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        every = intent?.getIntExtra("minutes", 0)?.takeIf { it > 0 }
            ?: getSharedPreferences("bm", MODE_PRIVATE).getInt("interval", 10)
        if (intent == null || intent.action == "START") {
            minutes = 0
            handler.removeCallbacks(tick)
            handler.postDelayed(tick, 60_000L)
        }
        return START_STICKY
    }
    private fun notification(title: String, body: String, ongoing: Boolean = true): Notification {
        val b = if (Build.VERSION.SDK_INT >= 26) Notification.Builder(this, "bm_xp") else Notification.Builder(this)
        return b.setContentTitle(title).setContentText(body).setSmallIcon(android.R.drawable.ic_dialog_info).setOngoing(ongoing).build()
    }
    private fun notifyUser(title: String, body: String) {
        getSystemService(NotificationManager::class.java).notify(2, notification(title, body, false))
    }
    override fun onDestroy() {
        handler.removeCallbacks(tick)
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
