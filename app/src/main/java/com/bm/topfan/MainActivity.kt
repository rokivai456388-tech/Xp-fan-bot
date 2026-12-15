package com.bm.topfan

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.text.InputType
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
        val prefs = getSharedPreferences("bm", Context.MODE_PRIVATE)
        val link = EditText(this).apply {
            hint = "YouTube Live লিংক"; setHintTextColor(0xFF7F8CA0.toInt()); setTextColor(0xFFFFFFFF.toInt())
            setText(prefs.getString("link", "")); setSingleLine()
        }
        val open = Button(this).apply { text = "YouTube-এ খুলুন" }
        val interval = EditText(this).apply {
            hint = "রিমাইন্ডার (মিনিট)"; setHintTextColor(0xFF7F8CA0.toInt()); setTextColor(0xFFFFFFFF.toInt())
            inputType = InputType.TYPE_CLASS_NUMBER; setText(prefs.getInt("interval", 10).toString())
        }
        val xp = label("", 18f, 0xFFFFD54F.toInt())
        fun showXp() { xp.text = "আমার XP (হাতে গোনা): ${prefs.getInt("xp", 0)}" }
        showXp()
        val plus = Button(this).apply { text = "+1 XP পেয়েছি" }
        val reset = Button(this).apply { text = "XP রিসেট" }
        root.addView(link); root.addView(open); root.addView(interval)
        root.addView(start); root.addView(stop)
        root.addView(xp); root.addView(plus); root.addView(reset); root.addView(help)
        open.setOnClickListener {
            val url = link.text.toString().trim()
            val uri = Uri.parse(url)
            if (uri.scheme == "https" && (uri.host?.endsWith("youtube.com") == true || uri.host == "youtu.be")) {
                prefs.edit().putString("link", url).apply()
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            } else Toast.makeText(this, "সঠিক https YouTube লিংক দিন", Toast.LENGTH_SHORT).show()
        }
        plus.setOnClickListener { prefs.edit().putInt("xp", prefs.getInt("xp", 0) + 1).apply(); showXp() }
        reset.setOnClickListener { prefs.edit().putInt("xp", 0).apply(); showXp() }
        start.setOnClickListener {
            val m = (interval.text.toString().toIntOrNull() ?: 10).coerceIn(1, 120)
            prefs.edit().putInt("interval", m).apply()
            val i = Intent(this, ReminderService::class.java).setAction("START").putExtra("minutes", m)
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
