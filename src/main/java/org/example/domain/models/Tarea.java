package org.example.domain.models;

import java.time.Instant;
import java.util.Objects;

public class Tarea {
    private final String id;
    private final String titulo;
    private final String descripcion;
    private final boolean prioritaria;
    private final String  cargoAsignado;
    private final Instant fechaCreacion;
    private final Instant fechaLimite;

    private Tarea(Builder builder) {
        this.id = builder.id;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.prioritaria = builder.prioritaria;
        this.cargoAsignado=builder.cargoAsignado;
        this.fechaCreacion = builder.fechaCreacion != null ? builder.fechaCreacion : Instant.now();
        this.fechaLimite = builder.fechaLimite;
    }

    // Getters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public boolean isPrioritaria() { return prioritaria; }
    public String getCargoAsignado() {
        return cargoAsignado;
    }
    public Instant getFechaCreacion() { return fechaCreacion; }
    public Instant getFechaLimite() { return fechaLimite; }

    public static class Builder {
        private String id;
        private String titulo;
        private String descripcion;
        private boolean prioritaria;
        private String cargoAsignado;
        private Instant fechaCreacion;
        private Instant fechaLimite;

        public Builder id(String id) { this.id = id; return this; }
        public Builder titulo(String titulo) { this.titulo = titulo; return this; }
        public Builder descripcion(String descripcion) { this.descripcion = descripcion; return this; }
        public Builder prioritaria(boolean prioritaria) { this.prioritaria = prioritaria; return this; }
        public Builder cargoAsignado(String cargoAsignado) { this.cargoAsignado = cargoAsignado; return this; }
        public Builder fechaCreacion(Instant fechaCreacion) { this.fechaCreacion = fechaCreacion; return this; }
        public Builder fechaLimite(Instant fechaLimite) { this.fechaLimite = fechaLimite; return this; }

        public Tarea build() {
            Objects.requireNonNull(id, "El id es requerido");
            Objects.requireNonNull(titulo, "El título es requerido");
            Objects.requireNonNull(cargoAsignado, "El cargo asignado es requerido");
            return new Tarea(this);
        }
    }

    public boolean esPrioritariaYEspecialista() {
        return prioritaria && cargoAsignado.trim().equals("ESPECIALISTA");
    }
}