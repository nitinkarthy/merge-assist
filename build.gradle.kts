plugins {
    kotlin("jvm") version "2.2.0"
}

group = "me.nitkart"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
//    implementation("io.github.tree-sitter:ktreesitter:0.24.1")
    implementation("com.github.javaparser:javaparser-symbol-solver-core:3.27.0")
    implementation("ai.koog:koog-agents:0.4.1")
    testImplementation(kotlin("test"))
    testImplementation("io.kotest:kotest-assertions-core:6.0.2")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}