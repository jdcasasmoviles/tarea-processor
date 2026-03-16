package org.example.infrastructure.adapter.input;

import com.example.api.TareasApi;
import com.example.api.model.ProcesarTareasResponse;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.example.domain.models.Tarea;
import org.example.infrastructure.adapter.input.mapper.TareaMapper;
import org.example.application.usercases.ProcesarTareasUseCase;
import java.util.List;

@ApplicationScoped
public class TareaController implements TareasApi {
    private static final org.jboss.logging.Logger LOG = org.jboss.logging.Logger.getLogger(TareaController.class);

    private final ProcesarTareasUseCase procesarTareasUseCase;
    private final TareaMapper tareaMapper;

    @Inject
    public TareaController(ProcesarTareasUseCase procesarTareasUseCase, TareaMapper tareaMapper) {
        this.procesarTareasUseCase = procesarTareasUseCase;
        this.tareaMapper = tareaMapper;
    }


    @Override
    @Timeout(5000)
    public Uni<ProcesarTareasResponse> procesarTareas(List<com.example.api.model.TareaRequest> tareasRequest) {
        LOG.debug("Recibidas {} tareas para procesar " + tareasRequest.size());
        List<Tarea> tareas = tareaMapper.toDomain(tareasRequest);
        return procesarTareasUseCase.ejecutar(tareas)
                .onFailure().recoverWithItem(throwable -> {
                    LOG.error("Error procesando tareas: " + throwable.getMessage());
                    return new ProcesarTareasResponse()
                                    .exitoso(Boolean.FALSE)
                                    .mensaje("ERROR: "+ throwable.getMessage())
                                    .cantidadProcesada(0);
                });
    }

}