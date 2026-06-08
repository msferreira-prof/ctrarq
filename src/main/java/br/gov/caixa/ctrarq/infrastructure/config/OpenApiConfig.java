package br.gov.caixa.ctrarq.infrastructure.config;

import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.ApplicationPath;
import org.eclipse.microprofile.openapi.annotations.Components;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.info.License;
import org.eclipse.microprofile.openapi.annotations.servers.Server;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

@OpenAPIDefinition(
        info = @Info(
                title = "API do CTRARQ - Sistema de Controle de Arquiteturas Corporativas",
                version = "1.0.0",
                description = "API responsável por gerir arquiteturas de referência para sistemas corporativos.",
                contact = @Contact(
                        name = "Marcos Ferreira",
                        email = "marcos.s.ferreira@caixa.gov.br"
                ),
                license = @License(
                        name = "CAIXA - Uso Interno",
                        url = "https://www.caixa.gov.br"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Servidor local de desenvolvimento")
        },
        tags = {
                @Tag(name = "Arquiteturas", description = "Operações relacionadas às arquiteturas de referência"),
                @Tag(name = "Sistemas", description = "Operações relacionadas aos sistemas corporativos"),
                @Tag(name = "Classificações", description = "Operações de classificação arquitetural"),
                @Tag(name = "Tecnologias", description = "Gestão de tecnologias recomendadas")
        },
        components = @Components(
                responses = {
                        @APIResponse(
                                name = "ok",
                                responseCode = "200",
                                description = "OK",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "{}",
                                                    "statusHttp": 200,
                                                    "mensagem": "Requisição bem-sucedida."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "created",
                                responseCode = "201",
                                description = "Created",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "{}",
                                                    "statusHttp": 201,
                                                    "mensagem": "Conteúdo processado e registrado."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "noContent",
                                responseCode = "204",
                                description = "No Content",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 204,
                                                    "mensagem": "Conteúdo processado com sucesso."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "badRequest",
                                responseCode = "400",
                                description = "Bad request",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 400,
                                                    "mensagem": "Erro ao processar o conteúdo recebido."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "notFound",
                                responseCode = "404",
                                description = "Object not found",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 404,
                                                    "mensagem": "Recurso solicitado não foi encontrado."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "conflict",
                                responseCode = "409",
                                description = "Conflict",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 409,
                                                    "mensagem": "Conflito de unicidade ao registra o conteúdo informado."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "internal Error",
                                responseCode = "500",
                                description = "Internal Server Error",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 500,
                                                    "mensagem": "Servidor reportou erro ao executar o recurso solicitado."
                                                } 
                                                """
                                ))

                        ),
                        @APIResponse(
                                name = "serviceUnavailable",
                                responseCode = "503",
                                description = "Service Unavailable",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(
                                        examples = """
                                                { 
                                                    "resultado": "null",
                                                    "statusHttp": 503,
                                                    "mensagem": "Servidor temporariamente indisponível. Tente mais tarde."
                                                } 
                                                """
                                ))

                        )
                },
                schemas = {
                        @Schema(
                                description = "Objeto de retorno em caso de erro na requisição",
                                name = "apiResponse",
                                type = SchemaType.OBJECT,
                                implementation = APIResponse.class
                        )
                }
        )
)
@ApplicationPath("api")
public class OpenApiConfig extends Application {

}