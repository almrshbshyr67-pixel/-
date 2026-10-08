package com.personal.apkfactory

import android.content.Context
import java.io.File

class ProjectManager(private val context: Context) {
    val root: File get() = File(context.filesDir, "projects/current")
    fun reset(){ if(root.exists()) root.deleteRecursively(); root.mkdirs() }
    fun write(files: List<ProjectFile>) {
        root.mkdirs()
        files.forEach { f ->
            val out=File(root,f.path); out.parentFile?.mkdirs(); out.writeText(f.content)
        }
    }
    fun read(path:String):String = File(root,path).takeIf{it.exists()}?.readText() ?: ""
    fun list():List<String> = if(root.exists()) root.walkTopDown().filter{it.isFile}.map{it.relativeTo(root).path}.sorted().toList() else emptyList()
}
