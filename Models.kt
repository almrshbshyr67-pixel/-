package com.personal.apkfactory

data class ProjectFile(val path:String, val content:String)
data class GeneratedProject(val projectName:String, val files:List<ProjectFile>)
