package com.example

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class TareaSimulation extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .contentTypeHeader("application/json")
    .acceptHeader("application/json")

  val tareaRequest = """
    [{
      "id": "${id}",
      "titulo": "Tarea ${id}",
      "descripcion": "Descripción de la tarea ${id}",
      "prioritaria": true,
      "cargoAsignado": "ESPECIALISTA"
    }]
  """

  val scn = scenario("Envío de Tareas")
    .repeat(10) {
      feed(Iterator.continually(Map("id" -> java.util.UUID.randomUUID().toString)))
        .exec(
          http("Procesar Tareas")
            .post("/api/tareas/procesar")
            .body(StringBody(tareaRequest))
            .check(status.is(200))
            .check(jsonPath("$.exitoso").is("true"))
        )
        .pause(100.milliseconds)
    }

  setUp(
    scn.inject(
      rampUsersPerSec(10) to 60 during (30.seconds),
      constantUsersPerSec(60) during (2.minutes)
    )
  ).protocols(httpProtocol)
}