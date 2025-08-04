plugins {
    kotlin("jvm") version "2.2.0"
}

group = "com.serranofp"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(23)
    compilerOptions.freeCompilerArgs.add("-Xcontext-parameters")
    dependencies {
        implementation("org.jetbrains.kotlin:kotlin-compiler:2.2.0")
    }
}