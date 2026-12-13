plugins {
    id("net.fabricmc.fabric-loom") version "1.17-SNAPSHOT"
    id("org.jetbrains.kotlin.jvm") version "2.2.20"
}

version = project.property("mod_version") as String
group = project.property("maven_group") as String

base {
    archivesName.set(project.property("archives_base_name") as String)
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
}

dependencies {
    add("minecraft", "com.mojang:minecraft:${project.property("minecraft_version")}")
    add("modImplementation", "net.fabricmc:fabric-loader:${project.property("loader_version")}")
    add("modImplementation", "net.fabricmc.fabric-api:fabric-api:${project.property("fabric_api_version")}")
    add("modImplementation", "net.fabricmc:fabric-language-kotlin:${project.property("fabric_kotlin_version")}")
}

kotlin {
    jvmToolchain(25)
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("fabric.mod.json") {
        expand("version" to project.version)
    }
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${project.base.archivesName.get()}" }
    }
}
