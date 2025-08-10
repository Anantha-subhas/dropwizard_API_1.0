plugins {
    kotlin("jvm") version "1.9.0"
    application
}

group = "com.example"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("EmployeeApplicationKt")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.dropwizard:dropwizard-core:1.3.29")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.0")
    implementation(kotlin("stdlib"))
}

kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.named<JavaExec>("run") {
    args = listOf("server", "src/main/resources/config.yml")
}
