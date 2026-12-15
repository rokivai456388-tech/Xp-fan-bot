BM TOP FAN XP ASSISTANT — Starter Android project

এটি একটি নিরাপদ companion/reminder অ্যাপের প্রাথমিক সোর্স কোড।
এটি YouTube-এর XP তৈরি করে না, Claim বাটন চাপতে পারে না, স্বয়ংক্রিয় কমেন্ট করে না।

গুরুত্বপূর্ণ সীমাবদ্ধতা:
- YouTube ভিডিও ব্যাকগ্রাউন্ডে চালানো/অন্য অ্যাপ থেকে নিয়ন্ত্রণ করা YouTube-এর অনুমোদিত playback পদ্ধতি ও Android-এর নিয়মের ওপর নির্ভরশীল।
- YouTube অ্যাপ বন্ধ করলে এই companion অ্যাপ ভিডিও চালিয়ে যেতে পারে না।
- এই সংস্করণে শুধু foreground reminder service আছে; Android 13+ এ notification permission দিতে হবে।
- Android-এর Battery Optimization বা নির্মাতার power management নোটিফিকেশন বিলম্বিত করতে পারে।

Build:
1. Android Studio বা AndroidIDE-তে ZIP extract করে project হিসেবে খুলুন।
2. Gradle sync শেষ হতে দিন।
3. Build > Build APK(s) চাপুন।
4. app/build/outputs/apk/debug/app-debug.apk থেকে APK পাবেন।

প্রথম সংস্করণে আছে:
- START/STOP
- foreground XP reminder service
- প্রতি ১০ মিনিটে manual XP-claim reminder

পরবর্তী ধাপে YouTube Live link input, rank/XP manual tracker, এবং UI উন্নত করা যাবে।
