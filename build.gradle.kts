plugins {
    id("org.jetbrains.kotlin.jvm") version "1.9.25" apply false
    id("org.jetbrains.kotlin.plugin.allopen") version "1.9.25" apply false
    id("com.google.devtools.ksp") version "1.9.25-1.0.20" apply false
    id("io.micronaut.application") version "4.5.4" apply false
    id("com.gradleup.shadow") version "8.3.7" apply false
    id("io.micronaut.aot") version "4.5.4" apply false
    id("io.micronaut.openapi") version "4.5.4" apply false
}

group = "org.example"
version = "0.1"

repositories {
    mavenCentral()
}