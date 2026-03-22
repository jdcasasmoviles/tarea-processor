package com.example.api.model;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("ProcesarTareasResponse")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-03-21T13:31:20.328207500-05:00[America/Lima]")
public class ProcesarTareasResponse   {
  private @Valid Boolean exitoso;
  private @Valid String mensaje;
  private @Valid Integer cantidadProcesada;

  /**
   * Indica si el procesamiento fue exitoso
   **/
  public ProcesarTareasResponse exitoso(Boolean exitoso) {
    this.exitoso = exitoso;
    return this;
  }

  
  @JsonProperty("exitoso")
  @NotNull
  public Boolean getExitoso() {
    return exitoso;
  }

  @JsonProperty("exitoso")
  public void setExitoso(Boolean exitoso) {
    this.exitoso = exitoso;
  }

  /**
   * Mensaje descriptivo del resultado
   **/
  public ProcesarTareasResponse mensaje(String mensaje) {
    this.mensaje = mensaje;
    return this;
  }

  
  @JsonProperty("mensaje")
  @NotNull
  public String getMensaje() {
    return mensaje;
  }

  @JsonProperty("mensaje")
  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  /**
   * Número de tareas procesadas y enviadas a Kafka
   * minimum: 0
   **/
  public ProcesarTareasResponse cantidadProcesada(Integer cantidadProcesada) {
    this.cantidadProcesada = cantidadProcesada;
    return this;
  }

  
  @JsonProperty("cantidadProcesada")
  @NotNull
 @Min(0)  public Integer getCantidadProcesada() {
    return cantidadProcesada;
  }

  @JsonProperty("cantidadProcesada")
  public void setCantidadProcesada(Integer cantidadProcesada) {
    this.cantidadProcesada = cantidadProcesada;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProcesarTareasResponse procesarTareasResponse = (ProcesarTareasResponse) o;
    return Objects.equals(this.exitoso, procesarTareasResponse.exitoso) &&
        Objects.equals(this.mensaje, procesarTareasResponse.mensaje) &&
        Objects.equals(this.cantidadProcesada, procesarTareasResponse.cantidadProcesada);
  }

  @Override
  public int hashCode() {
    return Objects.hash(exitoso, mensaje, cantidadProcesada);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProcesarTareasResponse {\n");
    
    sb.append("    exitoso: ").append(toIndentedString(exitoso)).append("\n");
    sb.append("    mensaje: ").append(toIndentedString(mensaje)).append("\n");
    sb.append("    cantidadProcesada: ").append(toIndentedString(cantidadProcesada)).append("\n");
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

