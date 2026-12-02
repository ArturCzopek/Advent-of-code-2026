plugins {
    kotlin("jvm") version "2.3.0"
    application
}

group = "pl.simplecoding"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}

application {
    mainClass.set("pl.simplecoding.aoc.MainKt")
}

// Run from the project root so that src/main/resources/inputs is found
tasks.named<JavaExec>("run") {
    workingDir = rootDir
}
