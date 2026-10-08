package com.personal.apkfactory

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class AiGateway {
    fun generate(apiKey:String, model:String, idea:String): GeneratedProject {
        require(apiKey.isNotBlank()) { "أدخل Gemini API Key أولاً" }
        val endpoint="https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=$apiKey"
        val prompt="""
أنت مولد مشاريع Android. أعد JSON فقط بلا Markdown بالشكل: {\"projectName\":\"...\",\"files\":[{\"path\":\"...\",\"content\":\"...\"}]}. أنشئ مشروع Android قابل للبناء باستخدام Kotlin وAndroid Views فقط، وضمّن settings.gradle.kts وbuild.gradle.kts وgradle.properties وapp/build.gradle.kts وapp/src/main/AndroidManifest.xml وبقية الملفات اللازمة. فكرة المستخدم: $idea
""".trimIndent()
        val body=JSONObject().put("contents",JSONArray().put(JSONObject().put("parts",JSONArray().put(JSONObject().put("text",prompt))))).toString()
        val c=URL(endpoint).openConnection() as HttpURLConnection
        c.requestMethod="POST"; c.doOutput=true; c.setRequestProperty("Content-Type","application/json")
        c.outputStream.use{it.write(body.toByteArray())}
        val raw=(if(c.responseCode in 200..299)c.inputStream else c.errorStream).bufferedReader().readText()
        if(c.responseCode !in 200..299) error("Gemini HTTP ${c.responseCode}: $raw")
        val text=JSONObject(raw).getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text").trim().removePrefix("```").removeSuffix("```").removePrefix("json").trim()
        val json=JSONObject(text); val arr=json.getJSONArray("files"); val files=buildList { for(i in 0 until arr.length()){val o=arr.getJSONObject(i); add(ProjectFile(o.getString("path"),o.getString("content"))) } }
        return GeneratedProject(json.optString("projectName","GeneratedApp"),files)
    }
}
