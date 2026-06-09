package br.gov.caixa.ctrarq.infrastructure.handler;

import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import br.gov.caixa.ctrarq.application.dto.response.ApiResponse;

public class GlobalExceptionHandler{

    @ServerExceptionMapper
    public Response handlerRegistroEmConflitoException(RegistroEmConflitoException e) {
        return buildResponse(Response.Status.CONFLICT, e.getMessage());
    }

    @ServerExceptionMapper
    public Response handlerRegistroNaoEncontradoException(RegistroNaoEncontradoException e) {
        return buildResponse(Response.Status.NOT_FOUND, e.getMessage());
    }

    @ServerExceptionMapper
    public Response handlerBadRequest(BadRequestException e) {
        return buildResponse(Response.Status.BAD_REQUEST, e.getMessage());
    }

    @ServerExceptionMapper
    public Response handlerNotFound(NotFoundException e) {
        return buildResponse(Response.Status.NOT_FOUND, e.getMessage());
    }

    @ServerExceptionMapper
    public Response handlerThorwable(Throwable t) {
        String mensagem = "Ocorreu um erro no servidor";
        return buildResponse(Response.Status.INTERNAL_SERVER_ERROR, mensagem);
    }

    private Response buildResponse(Response.Status status, String message) {
        ApiResponse<Object> apiResponse = new ApiResponse<>();
        apiResponse.setResultado(null);
        apiResponse.setStatusHttp(status.getStatusCode());
        apiResponse.setMensagem(message);

        return Response.status(status)
                .entity(apiResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
