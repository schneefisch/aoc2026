import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Kotlin 2.4.21 emits bytecode up to Java 26 only; compileJava must match or the build fails.
java {
    targetCompatibility = JavaVersion.toVersion(26)
}

kotlin {
    jvmToolchain(27)
    compilerOptions {
        jvmTarget = JvmTarget.JVM_26
        allWarningsAsErrors = true
    }
}

application {
    mainClass = "aoc.MainKt"
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = TestExceptionFormat.FULL
        showStackTraces = false
    }
    // Tests read these files at runtime; without this, edits there leave the task UP-TO-DATE.
    inputs.files(fileTree("inputs"), fileTree("examples"))
}
