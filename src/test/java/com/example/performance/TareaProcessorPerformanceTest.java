package com.example.performance;
/*
import org.example.application.usercases.ProcesarTareasUseCase;
import org.example.domain.models.Cargo;
import org.example.domain.models.Tarea;
import org.example.domain.ports.output.TareaKafkaPublisher;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.infrastructure.Infrastructure;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jboss.logging.Logger;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TareaProcessorPerformanceTest {
    private static final Logger LOG = Logger.getLogger(TareaProcessorPerformanceTest.class);

    private ProcesarTareasUseCase useCase;
    private TareaKafkaPublisher mockPublisher;

    @BeforeEach
    void setUp() {
        mockPublisher = mock(TareaKafkaPublisher.class);
        useCase = new ProcesarTareasUseCase(mockPublisher);

        // Simular publicación exitosa
        when(mockPublisher.publicarTareasPrioritarias(anyList()))
                .thenReturn(Uni.createFrom().item(
                        new TareaKafkaPublisher.ResultadoPublicacion(true, "Éxito", 2)
                ));
    }

    @Test
    void shouldHandle60TPS() throws InterruptedException {
        int totalRequests = 600; // 10 segundos a 60 TPS
        int targetTPS = 60;
        int batchSize = 10; // Tareas por request

        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);
        AtomicLong totalLatency = new AtomicLong(0);

        CountDownLatch latch = new CountDownLatch(totalRequests);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < totalRequests; i++) {
            final int requestId = i;

            // Espaciar requests para alcanzar 60 TPS
            long delayMs = (i * 1000) / targetTPS;

            Infrastructure.getDefaultWorkerPool().execute(() -> {
                try {
                    Thread.sleep(delayMs);

                    long requestStart = System.nanoTime();

                    List<Tarea> tareas = generarTareas(batchSize);

                    useCase.ejecutar(tareas)
                            .subscribe().with(
                                    response -> {
                                        long latency = (System.nanoTime() - requestStart) / 1_000_000; // ms
                                        totalLatency.addAndGet(latency);

                                        if (response.exitoso()) {
                                            successCount.incrementAndGet();
                                            //LOG.debug("Request {} exitoso en {}ms", requestId, latency);
                                        } else {
                                            failureCount.incrementAndGet();
                                           // LOG.warn("Request {} falló: {}", requestId, response.mensaje());
                                        }
                                        latch.countDown();
                                    },
                                    failure -> {
                                        //LOG.error("Request {} error: {}", requestId, failure.getMessage());
                                        failureCount.incrementAndGet();
                                        latch.countDown();
                                    }
                            );

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        latch.await();

        long totalTime = System.currentTimeMillis() - startTime;
        double actualTPS = (successCount.get() + failureCount.get()) / (totalTime / 1000.0);
        double avgLatency = totalLatency.get() / (double) (successCount.get() + failureCount.get());

        LOG.info("=== Resultados Prueba de Rendimiento ===");
        LOG.info("Tiempo total:  ms " + totalTime);
        LOG.info("Requests exitosos: " + successCount.get());
        LOG.info("Requests fallidos: " + failureCount.get());
        LOG.info("TPS actual: " + actualTPS);
        LOG.info("Latencia promedio:  ms " + avgLatency);
        LOG.info("========================================");

        assertTrue(actualTPS >= targetTPS * 0.9,
                String.format("TPS esperado >= %d, actual: %.2f", targetTPS, actualTPS));
        assertTrue(avgLatency < 1000,
                String.format("Latencia promedio debe ser < 1000ms, actual: %.2f", avgLatency));
    }

    @Test
    void shouldHandleConcurrentRequests() throws InterruptedException {
        int concurrentRequests = 100;
        int tareasPorRequest = 10;

        CountDownLatch latch = new CountDownLatch(concurrentRequests);
        AtomicInteger successCount = new AtomicInteger(0);

        long startTime = System.nanoTime();

        for (int i = 0; i < concurrentRequests; i++) {
            Uni.createFrom().item(generarTareas(tareasPorRequest))
                    .chain(useCase::ejecutar)
                    .subscribe().with(
                            response -> {
                                if (response.exitoso()) successCount.incrementAndGet();
                                latch.countDown();
                            },
                            failure -> latch.countDown()
                    );
        }

        latch.await();

        long duration = Duration.ofNanos(System.nanoTime() - startTime).toMillis();
        LOG.info("Procesados requests "+concurrentRequests+" concurrentes en ms " + duration);
        assertTrue(duration < 5000, "Debe procesar 100 requests concurrentes en menos de 5 segundos");
    }

    private List<Tarea> generarTareas(int count) {
        List<Tarea> tareas = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tareas.add(new Tarea.Builder()
                    .id(UUID.randomUUID().toString())
                    .titulo("Tarea " + i)
                    .descripcion("Descripción " + i)
                    .prioritaria(i % 2 == 0) // 50% prioritarias
                    .cargoAsignado(i % 3 == 0 ? Cargo.ESPECIALISTA : Cargo.JUNIOR) // ~33% especialista
                    .fechaCreacion(Instant.now())
                    .build());
        }
        return tareas;
    }
}*/