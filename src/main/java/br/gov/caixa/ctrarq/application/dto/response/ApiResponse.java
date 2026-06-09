package br.gov.caixa.ctrarq.application.dto.response;

import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class ApiResponse<T> {

    @Schema(
            description = "Resultado do método",
            implementation = String.class,
            type = SchemaType.STRING
    )
    private T resultado;

    public void setResultado(T result) {
        resultado =result;
    }
    public T getResultado() {
        return resultado;
    }

    @Schema(
            description = "Código de erro Http",
            implementation = String.class,
            type = SchemaType.INTEGER
    )

    private Integer statusHttp;
    public void setStatusHttp(Integer httpStatus) {
        statusHttp = httpStatus;
    }
    public Integer getStatusHttp() {
        return statusHttp;
    }

    @Schema(
            description = "Mensagem",
            implementation = String.class,
            type = SchemaType.STRING
    )
    private String mensagem;

    public void setMensagem(String message) {
        mensagem = message;
    }
    public String getMensagem() {
        return mensagem;
    }

    public ApiResponse() {}

    public ApiResponse(T resultado, Integer statusHttp, String mensagem) {
        this.resultado = resultado;
        this.statusHttp = statusHttp;
        this.mensagem = mensagem;
    }
}
