package org.example.infrastructure.adapter.input;

import com.example.api.model.ErrorResponse;
import com.example.api.model.ErrorResponseDetallesInner;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.eclipse.microprofile.faulttolerance.exceptions.TimeoutException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

@Provider
public class TimeoutExceptionMapper implements ExceptionMapper<TimeoutException> {
    @Override
    public Response toResponse(TimeoutException exception) {
        List<ErrorResponseDetallesInner> detalles = new ArrayList<>();
        detalles.add(new ErrorResponseDetallesInner()
                .campo(exception.getMessage().toString())
                .error(getStackTraceAsString(exception))
        );
        ErrorResponse error = new ErrorResponse()
                .statusCode(504)
                .codigo(ErrorResponse.CodigoEnum.valueOf("TIME_OUT"))
                .mensaje(exception.toString())
                .detalles(detalles);
        return Response
                .status(504) // Request Timeout
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }


    private String getStackTraceAsString(Throwable throwable) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        throwable.printStackTrace(pw);
        return sw.toString();
    }
}
