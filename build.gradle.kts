plugins {
    // Activa el soporte de Kotlin y el plugin para JSON
    kotlin("jvm") version "1.9.20"
    kotlin("plugin.serialization") version "1.9.20"
}

repositories {
    mavenCentral()
}

dependencies {
    // Las librerías de Ktor que estamos "descargando"
    implementation("io.ktor:ktor-server-core:2.3.12")
    implementation("io.ktor:ktor-server-netty:2.3.12")
    implementation("io.ktor:ktor-server-content-negotiation:2.3.12")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.12")

    // Necesario para ver los mensajes del servidor en la consola
    implementation("ch.qos.logback:logback-classic:1.4.11")
}
kotlin {
    jvmToolchain(21)
}

tasks.withType<JavaCompile> {
    targetCompatibility = "21"
    sourceCompatibility = "21"
}