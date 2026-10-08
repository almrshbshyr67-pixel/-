package com.personal.apkfactory

import java.io.File

class LocalBuildEngine(private val project: File, private val toolchain: File) {
    fun build(): String {
        val java=File(toolchain,"jdk/bin/java").takeIf{it.exists()} ?: File(System.getProperty("java.home"),"bin/java")
        val gradle=File(toolchain,"gradle/bin/gradle")
        val wrapper=File(project,"gradlew")
        val cmd=when { wrapper.exists() && File(project,"gradle/wrapper/gradle-wrapper.jar").exists()->listOf(wrapper.absolutePath,"assembleDebug"); gradle.exists()->listOf(gradle.absolutePath,"assembleDebug"); else->throw IllegalStateException("محرك البناء غير مجهز: أضف JDK وGradle وAndroid SDK/Build Tools إلى مجلد toolchain") }
        val pb=ProcessBuilder(cmd).directory(project).redirectErrorStream(true); pb.environment()["JAVA_HOME"]=java.parentFile.parentFile.absolutePath
        val p=pb.start(); val log=p.inputStream.bufferedReader().readText(); val code=p.waitFor();
        if(code!=0) throw IllegalStateException("فشل البناء (exit=$code)\\n$log")
        val apk=project.walkTopDown().firstOrNull{it.isFile && it.extension=="apk"} ?: throw IllegalStateException("انتهى البناء دون العثور على APK\\n$log")
        return apk.absolutePath+"\\n\\n"+log
    }
}
