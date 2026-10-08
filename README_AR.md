# مصنع APK الشخصي — v3

هذا المشروع يحول الفكرة إلى ملفات مشروع Android عبر Gemini، يحفظها محلياً، يعرض الكود والمعاينة، ثم يستدعي محرك بناء محلي حقيقي عندما تكون toolchain متوفرة.

## الموجود
- واجهة عربية RTL بسيطة.
- Gemini API Key + توليد مشروع من وصف طبيعي.
- JSON منظم `projectName/files`.
- حفظ ملفات المشروع محلياً.
- معاينة HTML عند وجود `index.html`.
- عرض الكود.
- LocalBuildEngine حقيقي يستدعي Gradle/gradlew ويلتقط سجل البناء وAPK.
- لا يوجد Cloud Build في التصميم.

## شرط البناء المحلي الحقيقي
يجب أن تكون JDK + Gradle + Android SDK + Build Tools موجودة في بيئة التشغيل. في نسخة الهاتف النهائية يمكن وضعها في `files/toolchain/` إذا كانت حزمة التوزيع المراد استخدامها متوافقة مع Android.

هذه الحزمة لا تدّعي أن أدوات Android الثقيلة مضمّنة؛ لا يمكن تحويلها إلى APK حقيقي داخل هذه البيئة بدون تلك الأدوات.

## البناء عبر GitHub

يوجد ملف جاهز في `.github/workflows/build-apk.yml` لبناء APK تلقائيًا على GitHub Actions. ارفع محتويات المشروع إلى Repository، ثم من Actions شغّل `Build APK`، وبعد انتهاء العملية حمّل الـAPK من Artifacts.
