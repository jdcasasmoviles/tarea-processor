package com.example.api.model;

import com.example.api.model.ErrorResponseDetallesInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("ErrorResponse")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-03-21T13:31:20.328207500-05:00[America/Lima]")
public class ErrorResponse   {
  private @Valid Integer statusCode;
  public enum CodigoEnum {

    BAD_REQUEST(String.valueOf("BAD_REQUEST")), VALIDATION_ERROR(String.valueOf("VALIDATION_ERROR")), KAFKA_ERROR(String.valueOf("KAFKA_ERROR")), INTERNAL_ERROR(String.valueOf("INTERNAL_ERROR")), SERVICE_UNAVAILABLE(String.valueOf("SERVICE_UNAVAILABLE")), TOO_MANY_REQUESTS(String.valueOf("TOO_MANY_REQUESTS")), TIME_OUT(String.valueOf("TIME_OUT"));


    private String value;

    CodigoEnum (String v) {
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
    public static CodigoEnum fromString(String s) {
        for (CodigoEnum b : CodigoEnum.values()) {
            // using Objects.toString() to be safe if value type non-object type
            // because types like 'int' etc. will be auto-boxed
            if (java.util.Objects.toString(b.value).equals(s)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected string value '" + s + "'");
    }

    @JsonCreator
    public static CodigoEnum fromValue(String value) {
        for (CodigoEnum b : CodigoEnum.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}

  private @Valid CodigoEnum codigo;
  private @Valid String mensaje;
  private @Valid List<@Valid ErrorResponseDetallesInner> detalles;

  /**
   * Número de code http
   **/
  public ErrorResponse statusCode(Integer statusCode) {
    this.statusCode = statusCode;
    return this;
  }

  
  @JsonProperty("statusCode")
  @NotNull
  public Integer getStatusCode() {
    return statusCode;
  }

  @JsonProperty("statusCode")
  public void setStatusCode(Integer statusCode) {
    this.statusCode = statusCode;
  }

  /**
   * Código de error específico
   **/
  public ErrorResponse codigo(CodigoEnum codigo) {
    this.codigo = codigo;
    return this;
  }

  
  @JsonProperty("codigo")
  @NotNull
  public CodigoEnum getCodigo() {
    return codigo;
  }

  @JsonProperty("codigo")
  public void setCodigo(CodigoEnum codigo) {
    this.codigo = codigo;
  }

  /**
   * Mensaje descriptivo del error
   **/
  public ErrorResponse mensaje(String mensaje) {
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
   * Detalles adicionales del error (para errores de validación)
   **/
  public ErrorResponse detalles(List<@Valid ErrorResponseDetallesInner> detalles) {
    this.detalles = detalles;
    return this;
  }

  
  @JsonProperty("detalles")
  public List<ErrorResponseDetallesInner> getDetalles() {
    return detalles;
  }

  @JsonProperty("detalles")
  public void setDetalles(List<@Valid ErrorResponseDetallesInner> detalles) {
    this.detalles = detalles;
  }

  public ErrorResponse addDetallesItem(ErrorResponseDetallesInner detallesItem) {
    if (this.detalles == null) {
      this.detalles = new ArrayList<>();
    }

    this.detalles.add(detallesItem);
    return this;
  }

  public ErrorResponse removeDetallesItem(ErrorResponseDetallesInner detallesItem) {
    if (detallesItem != null && this.detalles != null) {
      this.detalles.remove(detallesItem);
    }

    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorResponse errorResponse = (ErrorResponse) o;
    return Objects.equals(this.statusCode, errorResponse.statusCode) &&
        Objects.equals(this.codigo, errorResponse.codigo) &&
        Objects.equals(this.mensaje, errorResponse.mensaje) &&
        Objects.equals(this.detalles, errorResponse.detalles);
  }

  @Override
  public int hashCode() {
    return Objects.hash(statusCode, codigo, mensaje, detalles);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorResponse {\n");
    
    sb.append("    statusCode: ").append(toIndentedString(statusCode)).append("\n");
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    mensaje: ").append(toIndentedString(mensaje)).append("\n");
    sb.append("    detalles: ").append(toIndentedString(detalles)).append("\n");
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

