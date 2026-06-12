package br.gov.caixa.ctrarq.api.rest.resource;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.application.dto.request.SistemaCorporativoRequest;
import br.gov.caixa.ctrarq.application.dto.response.ApiResponse;
import br.gov.caixa.ctrarq.application.dto.response.SistemaCorporativoResponse;
import br.gov.caixa.ctrarq.application.messages.MensagensPadrao;
import br.gov.caixa.ctrarq.application.usecase.sistema.CadastrarSistemaCorporativoUseCase;
import br.gov.caixa.ctrarq.application.usecase.sistema.ClassificarSistemaUseCase;
import br.gov.caixa.ctrarq.application.usecase.sistema.ListarSistemaCorporativoUseCase;
import br.gov.caixa.ctrarq.domain.entity.ClassificacaoArquiteturalEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.infrastructure.mapper.SistemaCorporativoMapper;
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

@Path("/sistema-corporativo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Sistema Corporativo", description = "Operações relacionadas aos sistemas corporativos")
public class SistemaCorporativoResource {

    @Inject
    CadastrarSistemaCorporativoUseCase cadastrarUseCase;

    @Inject
    ListarSistemaCorporativoUseCase listarUseCase;

    @Inject
    ClassificarSistemaUseCase classificarSistemaUseCase;


    @POST
    @Transactional
    @Operation(description = "Cadastro de sistema corporativo",
            operationId = "SistemaCorporativo#cadastrar",
            summary = "Recebe uma sistema corporativo para cadastrar")
    @APIResponse(responseCode = "200", ref = "ok")
    @APIResponse(responseCode = "201", ref = "created")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "409", ref = "conflict")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    public ApiResponse<SistemaCorporativoEntity> cadastrar(SistemaCorporativoRequest sistemaRequest) {
        cadastrarUseCase.cadastrar(sistemaRequest);
        return new ApiResponse<>(null, Response.Status.CREATED.getStatusCode(), MensagensPadrao.PROCESSO_EXECUTADO_COM_SUCESSO);
    }

    @GET
    @Path("/arquiteturas/{idArquitetura}/sistemas")
    @Operation(description = "Listar sistemas corporativos por arquitetura de referência",
            operationId = "SistemaCorporativoApi#listarPorArquitetura",
            summary = "Retorna uma lista de sistemas corporativos cadastradas")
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
    public ApiResponse<List<SistemaCorporativoResponse>> listar(@PathParam("idArquitetura") Long id) {
        var listaSistemas = listarUseCase.listarPorArquitetura(id);
        var response = listaSistemas.stream()
                .map(SistemaCorporativoMapper::toResponse)
                .toList();
        return new ApiResponse<>(response, Response.Status.OK.getStatusCode(), MensagensPadrao.BUSCA_COM_SUCESSO);
    }

    @GET
    @Path("/sem-arquitetura")
    @Operation(description = "Listar sistemas corporativos sem classificação de arquitetura de referência cadastrada",
            operationId = "SistemaCorporativoApi#listarSemArquitetura",
            summary = "Retorna uma lista de sistemas corporativos cadastradas")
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
    public ApiResponse<List<SistemaCorporativoResponse>> listarClassificaoArquitetural() {
        var listaSistemas = listarUseCase.listarSemClassificacaoArquitetural();
        var response = listaSistemas.stream()
                .map(SistemaCorporativoMapper::toResponse)
                .toList();
        return new ApiResponse<>(response, Response.Status.OK.getStatusCode(), MensagensPadrao.BUSCA_COM_SUCESSO);
    }


    @POST
    @Path("/{idSistema}/classificacoes")
    @Transactional
    @Operation(description = "Classificação arquitetural de um sistema corporativo",
            operationId = "SistemaCorporativo#classificar",
            summary = "Recebe uma sistema corporativo para cadastrar")
    @APIResponse(responseCode = "200", ref = "ok")
    @APIResponse(responseCode = "201", ref = "created")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "409", ref = "conflict")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    public ApiResponse<ClassificacaoArquiteturalEntity> classificar(@PathParam("idSistema") Long idSistema,
                                                                    ClassificacaoArquiteturalRequest classificacaoRequest) {
        classificarSistemaUseCase.classificar(idSistema, classificacaoRequest);
        return new ApiResponse<>(null, Response.Status.CREATED.getStatusCode(), MensagensPadrao.PROCESSO_EXECUTADO_COM_SUCESSO);
    }

    @PUT
    @Path("/{idSistema}/reclassificacao")
    @Transactional
    @Operation(description = "Atualização da classificação arquitetural de sistema corporativo",
            operationId = "SistemaCorporativo#atualizarClassificacao",
            summary = "Recebe uma sistema corporativo para cadastrar")
    @APIResponse(responseCode = "200", ref = "ok")
    @APIResponse(responseCode = "201", ref = "created")
    @APIResponse(responseCode = "400", ref = "badRequest")
    @APIResponse(responseCode = "404", ref = "notFound")
    @APIResponse(responseCode = "409", ref = "conflict")
    @APIResponse(responseCode = "500", ref = "internalError")
    @APIResponse(responseCode = "503", ref = "serviceUnavailable")
    public ApiResponse<ClassificacaoArquiteturalEntity> atualizarClassificacao(Long idSistema, ClassificacaoArquiteturalRequest classificacaoRequest) {
        classificarSistemaUseCase.atualizarClassificacao(idSistema, classificacaoRequest);
        return new ApiResponse<>(null, Response.Status.CREATED.getStatusCode(), MensagensPadrao.PROCESSO_EXECUTADO_COM_SUCESSO);
    }

}
