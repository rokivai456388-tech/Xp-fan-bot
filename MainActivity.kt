package com.bm.topfan

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestNotificationPermission()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(0xFF080B16.toInt())
        }
        fun label(text: String, size: Float, color: Int = 0xFFFFFFFF.toInt()) =
            TextView(this).apply { this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER }
        root.addView(label("BM TOP FAN XP", 28f, 0xFF00E5FF.toInt()))
        root.addView(label("LIVE COMPANION • XP REMINDER", 12f, 0xFFB7C4D8.toInt()))
        status = label("স্ট্যাটাস: বন্ধ", 18f, 0xFF8CFFB0.toInt())
        root.addView(status)
        val start = Button(this).apply { text = "START XP REMINDER" }
        val stop = Button(this).apply { text = "STOP" }
        val help = label("লাইভ ভিডিও YouTube-এর অফিসিয়াল অ্যাপ/প্লেয়ারে চালু রাখুন। এই অ্যাপ XP তৈরি বা নিজে Claim করে না; শুধু সময় হলে মনে করায়।", 14f, 0xFFD8E2F0.toInt())
        root.addView(start); root.addView(stop); root.addView(help)
        start.setOnClickListener {
            val i = Intent(this, ReminderService::class.java).setAction("START")
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i) else startService(i)
            status.text = "স্ট্যাটাস: রিমাইন্ডার চালু"
        }
        stop.setOnClickListener {
            stopService(Intent(this, ReminderService::class.java))
            status.text = "স্ট্যাটাস: বন্ধ"
        }
        setContentView(root)
    }
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 7)
        }
    }
}
