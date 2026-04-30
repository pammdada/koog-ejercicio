plugins {
    kotlin("jvm") version "2.3.10"
}
group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("ch.qos.logback:logback-classic:1.4.11")
    implementation("ai.koog:koog-agents:0.7.1")
    implementation("com.google.firebase:firebase-admin:9.4.2")
    implementation("ai.koog:agents-features-memory:0.7.0")
}



kotlin {
    jvmToolchain(24)
}

tasks.test {
    useJUnitPlatform()
}