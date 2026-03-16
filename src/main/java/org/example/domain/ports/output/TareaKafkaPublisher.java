package org.example.domain.ports.output;

import io.smallrye.mutiny.Uni;
import org.example.domain.models.Tarea;
import java.util.List;

public interface TareaKafkaPublisher {
    Uni<ResultadoPublicacion> publicarTareasPrioritarias(List<Tarea> tareas);

    record ResultadoPublicacion(boolean exitoso, String mensaje, int cantidadPublicada) {}
}