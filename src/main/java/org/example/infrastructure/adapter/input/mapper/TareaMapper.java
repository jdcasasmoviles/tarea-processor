package org.example.infrastructure.adapter.input.mapper;
import com.example.api.model.TareaRequest;
import org.example.domain.models.Tarea;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class TareaMapper {

    public Tarea toDomain(TareaRequest request) {
        return new Tarea.Builder()
                .id(request.getId())
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .prioritaria(request.getPrioritaria())
                .cargoAsignado(String.valueOf(request.getCargoAsignado()))
                .fechaLimite(request.getFechaLimite() != null ?
                        Instant.ofEpochMilli(request.getFechaLimite()) : null)
                .build();
    }

    public List<Tarea> toDomain(List<TareaRequest> requests) {
        return requests.stream()
                .map(this::toDomain)
                .toList();
    }
}