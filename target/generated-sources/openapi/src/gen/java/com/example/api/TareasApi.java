package com.example.api;

import io.smallrye.mutiny.Uni;

import com.example.api.model.ErrorResponse;
import com.example.api.model.ProcesarTareasResponse;
import com.example.api.model.TareaRequest;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;


import java.io.InputStream;
import java.util.Map;
import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

/**
* Represents a collection of functions to interact with the API endpoints.
*/
@Path("/tareas/procesar")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-03-21T13:31:20.328207500-05:00[America/Lima]")
public interface TareasApi {

    /**
     * Recibe una lista de tareas, filtra aquellas que son prioritarias y están asignadas a especialistas, y las envía a un tópico de Kafka. Retorna un resumen del procesamiento. 
     *
     * @param tareaRequest 
     * @return Tareas procesadas exitosamente
     * @return Petición inválida
     * @return Error interno del servidor
     * @return Servicio no disponible
     * @return Error de Timeout
     * @return Demasiadas peticiones
     */
    @POST
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    Uni<ProcesarTareasResponse> procesarTareas(@Valid @NotNull List<@Valid TareaRequest> tareaRequest);

}
