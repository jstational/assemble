import java.io.File
import java.util.*

import org.gradle.jvm.tasks.Jar

plugins {
    java
}

val buildConfig: Map<String, String> = File(projectDir, "buildConfig").readLines().map{it.trim()}.filterNot{it.isEmpty() || it.startsWith("#")}.associate{it.substringBefore(" ") to it.substringAfter(" ", "").trim()}
fun getBuildConfig(name: String): String = buildConfig[name] ?: ""

val buildSetting: Map<String, String> = File(projectDir, "buildSettings").readLines().map{it.trim()}.filterNot{it.isEmpty() || it.startsWith("#")}.associate{it.substringBefore(" ") to it.substringAfter(" ", "").trim()}
fun getBuildSetting(name: String): String = buildSetting[name] ?: ""

val isWindows: Boolean = System.getProperty("os.name").lowercase().contains("windows")
val sdkRoot = System.getenv("ANDROID_HOME") ?: System.getenv("ANDROID_SDK_ROOT") ?: ""

val mindustryVersion: String = getBuildSetting("mindustryVersion")

fun getProvInBuildDir(fi: String): Provider<RegularFile> {return layout.buildDirectory.file(fi)}
fun getDirProvInBuildDir(fi: String): Provider<Directory> {return layout.buildDirectory.dir(fi)}
fun getFileInBuildDir(fi: String): File {return getProvInBuildDir(fi).get().asFile}

sourceSets.main.get().java.setSrcDirs(listOf(getBuildSetting("sourceDir")))

java {
    val javaVersion: String = getBuildSetting("javaVersion")
    val ver = if(javaVersion == "latest") JavaVersion.entries.last() else if(javaVersion == "mindustryJavaVersion") JavaVersion.VERSION_17 else try {JavaVersion.toVersion(javaVersion)} catch(e: IllegalArgumentException) {JavaVersion.VERSION_17}
    targetCompatibility = ver
    sourceCompatibility = ver
}

val tools = tasks.register("tools") {}

val jar = tasks.named<Jar>("jar") {
    dependsOn(tools)
    archiveFileName.set("jar.jar")
    from(sourceSets.main.get().output)
}

val dex = tasks.register("dex") {
    dependsOn(jar) 
    outputs.file(getProvInBuildDir("libs/dex.zip"))

    doLast {
        val d8Path: String = if(sdkRoot.isNotEmpty()) sdkRoot + "/build-tools/" + getBuildSetting("androidBuildToolsVer") + "/" + (if(isWindows) "d8.bat" else "d8") else (if(isWindows) "d8.bat" else "d8")
        val androidJar: String = if(sdkRoot.isNotEmpty()) sdkRoot + "/platforms/" + getBuildSetting("androidPlatformToolsVer") + "/android.jar" else "android.jar"

        println("d8 path: " + d8Path)
        println("Android jar path: " + androidJar)

        val hasD8: Boolean = File(d8Path).exists().also {if(!it) println("android build tools version " + getBuildConfig("androidBuildToolsVer") + " is not intalled")}
        val hasAndroidSDK: Boolean = File(androidJar).exists().also {if(!it) println("android platform tools version " + getBuildConfig("androidPlatformToolsVer") + " is not installed")}

        if(hasD8 && hasAndroidSDK) {
            getFileInBuildDir("libs/dex.zip").parentFile.mkdirs()

            val classpaths = configurations.compileClasspath.get().files + configurations.runtimeClasspath.get().files + File(androidJar)
            val commands = mutableListOf(d8Path, "--min-api", "14", "--output", getFileInBuildDir("libs/dex.zip").absolutePath, jar.get().archiveFile.get().asFile.absolutePath)

            classpaths.forEach {file -> 
                if(file.exists()) {
                    commands.add("--classpath")
                    commands.add(file.absolutePath)
                }
            }

            val process = ProcessBuilder(commands).directory(layout.buildDirectory.asFile.get()).redirectOutput(ProcessBuilder.Redirect.INHERIT).redirectError(ProcessBuilder.Redirect.INHERIT).start()
            val result: Int = process.waitFor()

            println("Dexing returned " + result)
            if(!getProvInBuildDir("libs/dex.zip").get().getAsFile().exists()) println("libs/dex.zip does not exist, an error occurred while dexing")
        }
    }
}

tasks.register<Jar>("deploy") {
    dependsOn(dex)
    archiveFileName.set(project.name + ".jar")

    from(zipTree(getProvInBuildDir("libs/jar.jar")))
    from(provider {
        val f = getFileInBuildDir("libs/dex.zip")
        if(f.exists()) zipTree(f) else files()
    })
    from(getBuildSetting("coreDir")) {include(getBuildSetting("assetDir") + "/**")}
    from(getBuildSetting("rootAssetDir"))
    from(projectDir) {include("mod.json")}
}

dependencies {
    compileOnly(if(mindustryVersion == "be") "Anuken:MindustryBuilds:latest" else "Anuken:Mindustry:" + mindustryVersion)
}
repositories {
    mavenCentral()

    ivy { // release
        url = uri("https://github.com/")
        patternLayout {artifact("/[organisation]/[module]/releases/download/[revision]/dependencies.jar")}
        metadataSources {artifact()}
    }

    ivy { // latest
        url = uri("https://github.com/")
        patternLayout {artifact("/[organisation]/[module]/releases/[revision]/download/dependencies.jar")}
        metadataSources{artifact()}
    }

    ivy { // newest
        url = uri("https://github.com/")
        patternLayout {artifact("/[organisation]/[module]/releases/download/master/[revision].jar")}
        metadataSources {artifact()}
    }
}