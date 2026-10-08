# رفع المشروع إلى GitHub وبناء APK

1. فك ضغط `PersonalAPKFactory_v3.zip`.
2. أنشئ Repository جديد على GitHub.
3. ارفع **محتويات المجلد** إلى المستودع، بحيث يكون `build.gradle.kts` و`settings.gradle.kts` في الجذر.
4. بعد الرفع افتح تبويب **Actions**.
5. اختر **Build APK** ثم **Run workflow**.
6. بعد انتهاء البناء افتح نتيجة الـworkflow وانزل إلى **Artifacts**.
7. حمّل `PersonalAPKFactory-debug` وستجد داخله ملف APK.

المشروع يحتوي Workflow جاهزًا يستخدم JDK 17 وGradle 8.9 على GitHub Actions. لا تحتاج تثبيت Android SDK على هاتفك من أجل بناء **هذا المصنع نفسه** على GitHub؛ بيئة GitHub هي التي توفر أدوات Android اللازمة.
