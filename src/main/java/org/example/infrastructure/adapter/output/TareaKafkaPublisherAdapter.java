package org.example.infrastructure.adapter.output;

import com.example.domain.model.avro.TareaAvro;
import com.example.domain.model.avro.CargoEnum;
import io.smallrye.mutiny.Uni;
import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.OnOverflow;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.example.domain.models.Tarea;
import org.example.domain.ports.output.TareaKafkaPublisher;
import java.time.Instant;
import java.util.List;

import io.smallrye.reactive.messaging.MutinyEmitter;

@ApplicationScoped
public class TareaKafkaPublisherAdapter implements TareaKafkaPublisher {
    private static final org.jboss.logging.Logger LOG = org.jboss.logging.Logger.getLogger(TareaKafkaPublisherAdapter.class);

    @Channel("tareas-prioritarias-out")
    @OnOverflow(value = OnOverflow.Strategy.BUFFER, bufferSize = 1000)
    MutinyEmitter<TareaAvro> emitter;

    @Override
    public Uni<ResultadoPublicacion> publicarTareasPrioritarias(List<Tarea>  tareas) {
        LOG.info("sendToKafka");
        TareaAvro data = mapToAvro(tareas.get(0));
        LOG.info("Publicando {} tareas prioritarias a Kafka " + data);
        Message<TareaAvro> message = Message.of(data).addMetadata(OutgoingKafkaRecordMetadata.<TareaAvro>builder()
                .build());
        LOG.info("sendToKafka llenados data");
        return emitter.sendMessage(message).flatMap(item -> {
            LOG.info("sendToKafka a topico");
            return Uni.createFrom().item(new ResultadoPublicacion(Boolean.TRUE, "Publicado", 1));
        }).onFailure().recoverWithUni(error -> {
            LOG.error("sendToKafka  error: " + error.getMessage());
            return Uni.createFrom().item(new ResultadoPublicacion(Boolean.FALSE, error.getMessage(), 0));
        });
    }

    private TareaAvro mapToAvro(Tarea tarea) {
        return TareaAvro.newBuilder()
                .setId(tarea.getId())
                .setTitulo(tarea.getTitulo())
                .setDescripcion(tarea.getDescripcion())
                .setPrioritaria(tarea.isPrioritaria())
                .setCargoAsignado(CargoEnum.valueOf(tarea.getCargoAsignado()))
                .setFechaLimite(Instant.ofEpochSecond(tarea.getFechaLimite() != null ?
                        tarea.getFechaLimite().toEpochMilli() : null))
                .build();
    }

}