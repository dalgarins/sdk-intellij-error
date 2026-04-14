fun properties(key: String) = providers.gradleProperty(key)
fun environment(key: String) = providers.environmentVariable(key)

plugins {
    id("groovy")
    kotlin("jvm")
    id("org.jetbrains.intellij.platform.module")
}

group = "co.anbora.labs"
version = "1.0.0"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

// Set the JVM language level used to build the project.
kotlin {
    jvmToolchain(properties("javaVersion").get().toInt())
}

dependencies {
    intellijPlatform {
        create(properties("platformType"), properties("platformVersion"))

        // Plugin Dependencies. Uses `platformBundledPlugins` property from the gradle.properties file for bundled IntelliJ Platform plugins.
        bundledPlugins(properties("platformBundledPlugins").map { it.split(',') })

        // Plugin Dependencies. Uses `platformPlugins` property from the gradle.properties file for plugin from JetBrains Marketplace.
        plugins(properties("platformPlugins").map { it.split(',') })
    }
    compileOnly("org.codehaus.groovy:groovy-all:3.0.25")
}

tasks.compileGroovy {
    destinationDirectory.set(file("build/resources/main/groovy/classes"))
    sourceCompatibility = properties("javaVersion").get()
    targetCompatibility = properties("javaVersion").get()
}