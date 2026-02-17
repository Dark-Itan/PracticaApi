package org.example // <-- Asegúrate de que esto coincida con tu carpeta

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    println("Arrancando el servidor en http://localhost:8080")
    embeddedServer(Netty, port = 8080) {
        // Esto es lo que permite que tu API envíe JSON a Android
        install(ContentNegotiation) {
            json()
        }

        routing {
            get("/") {
                call.respondText("¡Servidor Ktor funcionando!")
            }

            // Esta ruta es la que usará tu Retrofit más adelante
            get("/saludo") {
                call.respond(mapOf("mensaje" to "Hola desde Ktor para Android"))
            }
        }
    }.start(wait = true)
}