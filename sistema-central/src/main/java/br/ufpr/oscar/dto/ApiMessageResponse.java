package br.ufpr.oscar.dto;

public class ApiMessageResponse {
    private boolean sucesso;
    private String mensagem;

    public ApiMessageResponse(boolean sucesso, String mensagem) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }
}
