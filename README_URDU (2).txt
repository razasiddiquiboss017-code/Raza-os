RAZA OS - موبائل سے APK بنانے کا پروجیکٹ

یہ ZIP سورس پروجیکٹ ہے، APK نہیں۔ اس میں GitHub Actions کی build فائل شامل ہے تاکہ GitHub پر cloud build چلایا جا سکے۔

موبائل سے طریقہ:
1. GitHub پر اپنا اکاؤنٹ بنائیں یا سائن اِن کریں۔
2. New repository بنائیں، نام RAZA-OS رکھیں۔
3. اس ZIP کو Extract کریں۔
4. فولڈر کی تمام فائلیں، بشمول .github فولڈر، repository میں upload کریں۔
5. GitHub repository میں Actions ٹیب کھولیں۔
6. "Build RAZA OS APK" workflow منتخب کریں اور "Run workflow" دبائیں۔
7. Build کامیاب ہو تو workflow run کے Artifacts میں "RAZA-OS-debug-APK" ڈاؤن لوڈ کریں۔
8. Artifact ZIP کھولیں؛ اندر app-debug.apk ہوگی۔

نوٹ:
- GitHub اکاؤنٹ اور انٹرنیٹ ضروری ہیں۔
- اگر build ناکام ہو تو Actions error کا screenshot بھیجیں۔
- یہ بنیادی Android ایپ ہے، مکمل operating system نہیں۔
- آواز سننے کے لیے مائیک بٹن دبانا ہوگا؛ ہمیشہ پس منظر میں wake word موجود نہیں۔
- سورس پروجیکٹ ابھی حقیقی فون پر ٹیسٹ نہیں ہوا۔
