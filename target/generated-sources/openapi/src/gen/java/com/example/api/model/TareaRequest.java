package com.example.api.model;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("TareaRequest")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-03-21T13:31:20.328207500-05:00[America/Lima]")
public class TareaRequest   {
  private @Valid String id;
  private @Valid String titulo;
  private @Valid String descripcion;
  private @Valid Boolean prioritaria = false;
  public enum CargoAsignadoEnum {

    ESPECIALISTA(String.valueOf("ESPECIALISTA")), JUNIOR(String.valueOf("JUNIOR")), SENIOR(String.valueOf("SENIOR"));


    private String value;

    CargoAsignadoEnum (String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    @Override
    @JsonValue
    public String toString() {
        return String.valueOf(value);
    }

    /**
     * Convert a String into String, as specified in the
     * <a href="https://download.oracle.com/otndocs/jcp/jaxrs-2_0-fr-eval-spec/index.html">See JAX RS 2.0 Specification, section 3.2, p. 12</a>
     */
    public static CargoAsignadoEnum fromString(String s) {
        for (CargoAsignadoEnum b : CargoAsignadoEnum.values()) {
            // using Objects.toString() to be safe if value type non-object type
            // because types like 'int' etc. will be auto-boxed
            if (java.util.Objects.toString(b.value).equals(s)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected string value '" + s + "'");
    }

    @JsonCreator
    public static CargoAsignadoEnum fromValue(String value) {
        for (CargoAsignadoEnum b : CargoAsignadoEnum.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}

  private @Valid CargoAsignadoEnum cargoAsignado;
  private @Valid Long fechaLimite;

  /**
   * Identificador único de la tarea
   **/
  public TareaRequest id(String id) {
    this.id = id;
    return this;
  }

  
  @JsonProperty("id")
  @NotNull
 @Pattern(regexp="^[A-Za-z0-9-_]+$") @Size(min=3,max=50)  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Título descriptivo de la tarea
   **/
  public TareaRequest titulo(String titulo) {
    this.titulo = titulo;
    return this;
  }

  
  @JsonProperty("titulo")
  @NotNull
 @Size(min=3,max=200)  public String getTitulo() {
    return titulo;
  }

  @JsonProperty("titulo")
  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  /**
   * Descripción detallada de la tarea
   **/
  public TareaRequest descripcion(String descripcion) {
    this.descripcion = descripcion;
    return this;
  }

  
  @JsonProperty("descripcion")
 @Size(max=1000)  public String getDescripcion() {
    return descripcion;
  }

  @JsonProperty("descripcion")
  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  /**
   * Indica si la tarea es prioritaria
   **/
  public TareaRequest prioritaria(Boolean prioritaria) {
    this.prioritaria = prioritaria;
    return this;
  }

  
  @JsonProperty("prioritaria")
  public Boolean getPrioritaria() {
    return prioritaria;
  }

  @JsonProperty("prioritaria")
  public void setPrioritaria(Boolean prioritaria) {
    this.prioritaria = prioritaria;
  }

  /**
   * Cargo al que está asignada la tarea
   **/
  public TareaRequest cargoAsignado(CargoAsignadoEnum cargoAsignado) {
    this.cargoAsignado = cargoAsignado;
    return this;
  }

  
  @JsonProperty("cargoAsignado")
  @NotNull
  public CargoAsignadoEnum getCargoAsignado() {
    return cargoAsignado;
  }

  @JsonProperty("cargoAsignado")
  public void setCargoAsignado(CargoAsignadoEnum cargoAsignado) {
    this.cargoAsignado = cargoAsignado;
  }

  /**
   * Fecha límite en timestamp (milisegundos desde epoch)
   * minimum: 0
   **/
  public TareaRequest fechaLimite(Long fechaLimite) {
    this.fechaLimite = fechaLimite;
    return this;
  }

  
  @JsonProperty("fechaLimite")
 @Min(0L)  public Long getFechaLimite() {
    return fechaLimite;
  }

  @JsonProperty("fechaLimite")
  public void setFechaLimite(Long fechaLimite) {
    this.fechaLimite = fechaLimite;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TareaRequest tareaRequest = (TareaRequest) o;
    return Objects.equals(this.id, tareaRequest.id) &&
        Objects.equals(this.titulo, tareaRequest.titulo) &&
        Objects.equals(this.descripcion, tareaRequest.descripcion) &&
        Objects.equals(this.prioritaria, tareaRequest.prioritaria) &&
        Objects.equals(this.cargoAsignado, tareaRequest.cargoAsignado) &&
        Objects.equals(this.fechaLimite, tareaRequest.fechaLimite);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, titulo, descripcion, prioritaria, cargoAsignado, fechaLimite);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TareaRequest {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    titulo: ").append(toIndentedString(titulo)).append("\n");
    sb.append("    descripcion: ").append(toIndentedString(descripcion)).append("\n");
    sb.append("    prioritaria: ").append(toIndentedString(prioritaria)).append("\n");
    sb.append("    cargoAsignado: ").append(toIndentedString(cargoAsignado)).append("\n");
    sb.append("    fechaLimite: ").append(toIndentedString(fechaLimite)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


}

