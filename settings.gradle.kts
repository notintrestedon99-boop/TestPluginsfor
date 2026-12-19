rootProject.name = "CloudstreamPlugins"

// يضم كل مجلد مزوّد (Provider) تلقائيًا
val disabled = listOf<String>()
File(rootDir, ".").eachDir { dir ->
    if (!disabled.contains(dir.name) && File(dir, "build.gradle.kts").exists()) {
        include(dir.name)
    }
}

fun File.eachDir(block: (File) -> Unit) {
    listFiles()?.filter { it.isDirectory && !it.name.startsWith(".") }?.forEach(block)
}
