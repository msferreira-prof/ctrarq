package br.gov.caixa.ctrarq.api.rest.resource;

import br.gov.caixa.ctrarq.application.dto.response.ArquiteturaReferenciaResponse;
import br.gov.caixa.ctrarq.application.messages.MensagensPadrao;
import br.gov.caixa.ctrarq.application.dto.request.ArquiteturaReferenciaRequest;
import br.gov.caixa.ctrarq.application.dto.response.ApiResponse;
import br.gov.caixa.ctrarq.application.usecase.arquitetura.CadastrarArquiteturaReferenciaUseCase;
import br.gov.caixa.ctrarq.application.usecase.arquitetura.ConsultarArquiteturaReferenciaUseCase;
import br.gov.caixa.ctrarq.application.usecase.arquitetura.InativarArquiteturaReferenciaUseCase;
import br.gov.caixa.ctrarq.application.usecase.arquitetura.ListarArquiteturaReferenciaUseCase;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.mapper.ArquiteturaReferenciaMapper;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/arquitetura-referencia")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Arquitetura Referencial", description = "Operações relacionadas às arquiteturas de referência")
public class ArquiteturaReferenciaResource {

    @Inject
    CadastrarArquiteturaReferenciaUseCase cadastrarUseCase;

    @Inject
    ConsultarArquiteturaReferenciaUseCase buscarUseCase;

    @Inject
    ListarArquiteturaReferenciaUseCase listarUseCase;

    @Inject
    InativarArquiteturaReferenciaUseCase inativarUseCase;

    @POST
    @Transactional
    @Operation(description = "Cadastro de arquitetura de referência",
            operationId = "ArquiteturaReferenciaApi#cadastrar",
            summary = "Recebe uma arquitetura de referência para cadastrar")
    @APIResponse(responseCode = "200", ref = "ok")
    @APIResponse(responseCode = "201", ref = "created")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "409", ref = "conflict")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    public ApiResponse<ArquiteturaReferenciaEntity> cadastrar(ArquiteturaReferenciaRequest arquiteturaRequest) {
        cadastrarUseCase.cadastrar(arquiteturaRequest);
        return new ApiResponse<>(null, Response.Status.CREATED.getStatusCode(), MensagensPadrao.PROCESSO_EXECUTADO_COM_SUCESSO);
    }

    @GET
    @Operation(description = "Consulta de arquitetura de referência por identificador",
            operationId = "ArquiteturaReferenciaApi#consultarPorId",
            summary = "Retorna uma arquitetura de referência para o identificador informado")
    @APIResponse(responseCode = "204", ref = "noContent")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    @APIResponse(
            name = "ok",
            responseCode = "200",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            implementation = ApiResponse.class,
                            type = SchemaType.OBJECT
                    )
            ),
            description = "Consulta realizada com sucesso"
    )
    @Path("/{id}")
    public ApiResponse<ArquiteturaReferenciaResponse> consultarPorId(@PathParam("id") Long id) {
        var response = ArquiteturaReferenciaMapper.toResponse(buscarUseCase.consultarPorId(id));
        return new ApiResponse<>(response, Response.Status.OK.getStatusCode(), MensagensPadrao.BUSCA_COM_SUCESSO);
    }

    @GET
    @Operation(description = "Listar arquiteturas de referência",
            operationId = "ArquiteturaReferenciaApi#listar",
            summary = "Retorna uma lista de arquiteturas de referência cadastradas")
    @APIResponse(responseCode = "204", ref = "noContent")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    @APIResponse(
            name = "ok",
            responseCode = "200",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            implementation = ApiResponse.class,
                            type = SchemaType.ARRAY
                    )
            ),
            description = "Consulta realizada com sucesso"
    )
    public ApiResponse<List<ArquiteturaReferenciaResponse>> listar() {
        var listaArquiteturas = listarUseCase.listarTodas();
        var response = listaArquiteturas.stream()
                .map(ArquiteturaReferenciaMapper::toResponse)
                .toList();
        return new ApiResponse<>(response, Response.Status.OK.getStatusCode(), MensagensPadrao.BUSCA_COM_SUCESSO);
    }

    @PATCH
    @Path("/{id}/inativar")
    @Operation(
            description = "Inativa uma arquitetura de referência preservando o histórico",
            operationId = "ArquiteturaReferenciaApi#inativar",
            summary = "Inativa uma arquitetura de referência"
    )
    @APIResponse(responseCode = "200", ref = "ok")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "409", ref = "conflict")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    public ApiResponse<Void> inativar(@PathParam("id") Long id) {
        inativarUseCase.inativar(id);
        return new ApiResponse<>(null, Response.Status.OK.getStatusCode(), MensagensPadrao.INATIVACAO_COM_SUCESSO);
    }
}

