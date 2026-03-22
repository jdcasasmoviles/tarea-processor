package com.example.api.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("ErrorResponse_detalles_inner")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-03-21T13:31:20.328207500-05:00[America/Lima]")
public class ErrorResponseDetallesInner   {
  private @Valid String campo;
  private @Valid String error;

  /**
   * Campo que causó el error
   **/
  public ErrorResponseDetallesInner campo(String campo) {
    this.campo = campo;
    return this;
  }

  
  @JsonProperty("campo")
  public String getCampo() {
    return campo;
  }

  @JsonProperty("campo")
  public void setCampo(String campo) {
    this.campo = campo;
  }

  /**
   * Descripción del error específico
   **/
  public ErrorResponseDetallesInner error(String error) {
    this.error = error;
    return this;
  }

  
  @JsonProperty("error")
  public String getError() {
    return error;
  }

  @JsonProperty("error")
  public void setError(String error) {
    this.error = error;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorResponseDetallesInner errorResponseDetallesInner = (ErrorResponseDetallesInner) o;
    return Objects.equals(this.campo, errorResponseDetallesInner.campo) &&
        Objects.equals(this.error, errorResponseDetallesInner.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(campo, error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorResponseDetallesInner {\n");
    
    sb.append("    campo: ").append(toIndentedString(campo)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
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

