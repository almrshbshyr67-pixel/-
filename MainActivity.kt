package com.personal.apkfactory

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.webkit.WebView
import android.widget.*
import java.io.File
import kotlin.concurrent.thread

class MainActivity: Activity(){
 private lateinit var pm:ProjectManager; private val ai=AiGateway(); private lateinit var idea:EditText; private lateinit var key:EditText; private lateinit var log:TextView; private lateinit var code:TextView; private lateinit var preview:WebView
 override fun onCreate(b:Bundle?){super.onCreate(b); pm=ProjectManager(this); buildUi()}
 private fun buildUi(){
  val root=LinearLayout(this); root.orientation=LinearLayout.VERTICAL; root.setPadding(18,18,18,18); root.setBackgroundColor(Color.rgb(11,16,32));
  val title=TextView(this); title.text="مصنع APK الشخصي"; title.textSize=24f; title.setTextColor(Color.WHITE); title.gravity=Gravity.RIGHT; root.addView(title,lp())
  key=EditText(this); key.hint="Gemini API Key"; key.setTextColor(Color.WHITE); key.setHintTextColor(Color.GRAY); root.addView(key,lp())
  idea=EditText(this); idea.hint="اكتب فكرة التطبيق بالتفصيل..."; idea.setTextColor(Color.WHITE); idea.setHintTextColor(Color.GRAY); idea.minLines=5; idea.gravity=Gravity.TOP or Gravity.RIGHT; root.addView(idea,lp())
  val row=LinearLayout(this); row.gravity=Gravity.RIGHT
  val gen=Button(this); gen.text="إنشاء / تحديث"; gen.setOnClickListener{generate()}; row.addView(gen)
  val build=Button(this); build.text="بناء APK"; build.setOnClickListener{buildApk()}; row.addView(build); root.addView(row,lp())
  val tabs=LinearLayout(this); listOf("المعاينة","الكود","APK").forEachIndexed{idx,t-> val x=Button(this);x.text=t;x.setOnClickListener{showTab(idx)};tabs.addView(x,LinearLayout.LayoutParams(0,55,1f))};root.addView(tabs)
  preview=WebView(this); preview.settings.javaScriptEnabled=true; root.addView(preview,LinearLayout.LayoutParams(-1,0,1f))
  code=TextView(this);code.setTextColor(Color.WHITE);code.setTextIsSelectable(true);code.visibility=View.GONE;root.addView(code,LinearLayout.LayoutParams(-1,0,1f))
  log=TextView(this);log.setTextColor(Color.LTGRAY);log.text="جاهز.";root.addView(log,LinearLayout.LayoutParams(-1,130f))
  setContentView(root)
 }
 private fun lp()=LinearLayout.LayoutParams(-1,LinearLayout.LayoutParams.WRAP_CONTENT)
 private fun generate(){val k=key.text.toString();val i=idea.text.toString(); if(i.isBlank()){log.text="اكتب فكرة التطبيق.";return};log.text="جاري التوليد...";thread{try{val p=ai.generate(k,"gemini-2.0-flash",i);pm.reset();pm.write(p.files);runOnUiThread{code.text=p.files.joinToString("\\n\\n"){ "// ${it.path}\\n${it.content}" };log.text="تم إنشاء ${p.files.size} ملف.";showPreview()}}catch(e:Exception){runOnUiThread{log.text="خطأ: ${e.message}"}}}}
 private fun showPreview(){val f=File(pm.root,"index.html");if(f.exists())preview.loadUrl(f.toURI().toString()) else preview.loadData("<h3>لا توجد معاينة HTML</h3>","text/html","UTF-8")}
 private fun showTab(i:Int){preview.visibility=if(i==0)View.VISIBLE else View.GONE;code.visibility=if(i==1)View.VISIBLE else View.GONE;if(i==0)showPreview();if(i==2)log.text="اضغط بناء APK. يلزم توفر toolchain محلية."}
 private fun buildApk(){log.text="جاري البناء المحلي...";thread{try{val r=LocalBuildEngine(pm.root,File(filesDir,"toolchain")).build();runOnUiThread{log.text="تم البناء: $r"}}catch(e:Exception){runOnUiThread{log.text=e.message}}}}
}
