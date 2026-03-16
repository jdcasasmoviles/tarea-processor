package org.example.application.usercases;

import com.example.api.model.ProcesarTareasResponse;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.example.domain.models.Tarea;
import org.example.domain.ports.output.TareaKafkaPublisher;
import org.jboss.logging.Logger;

import java.util.List;

@ApplicationScoped
public class ProcesarTareasUseCase {
    private static final org.jboss.logging.Logger LOG = Logger.getLogger(ProcesarTareasUseCase.class);

    private final TareaKafkaPublisher tareaKafkaPublisher;

    @Inject
    public ProcesarTareasUseCase(TareaKafkaPublisher tareaKafkaPublisher) {
        this.tareaKafkaPublisher = tareaKafkaPublisher;
    }

    public Uni<ProcesarTareasResponse> ejecutar(List<Tarea> tareas) {
        LOG.info("Procesando {} tareas " + tareas.size());
        var tareasPrioritarias = filtrarTareasPrioritariasYEspecialista(tareas);
        if (tareasPrioritarias.isEmpty()) {
            return Uni.createFrom().item(
                    new ProcesarTareasResponse()
                            .exitoso(Boolean.TRUE)
                            .mensaje("No hay tareas prioritarias")
                            .cantidadProcesada(0)
            );
        }
        return tareaKafkaPublisher.publicarTareasPrioritarias(tareasPrioritarias)
                .map(resultadoPublicacion ->
                        new ProcesarTareasResponse()
                                .exitoso(resultadoPublicacion.exitoso())
                                .mensaje( resultadoPublicacion.mensaje())
                                .cantidadProcesada(resultadoPublicacion.cantidadPublicada())
                ).onFailure().recoverWithItem(throwable -> {
                    LOG.error("Error publicando tareas:  " + throwable.getMessage());
                    return new ProcesarTareasResponse();
                });
    }

    private List<Tarea> filtrarTareasPrioritariasYEspecialista(List<Tarea> tareas) {
        return tareas.stream()
                .filter(Tarea::esPrioritariaYEspecialista)
                .toList();
    }

}