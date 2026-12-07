package br.ufpr.oscar.dto;

public class VotoRequest {
    private Long usuarioId;
    private Integer token;
    private String filmeId;
    private String filmeNome;
    private String diretorId;
    private String diretorNome;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Integer getToken() {
        return token;
    }

    public void setToken(Integer token) {
        this.token = token;
    }

    public String getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(String filmeId) {
        this.filmeId = filmeId;
    }

    public String getFilmeNome() {
        return filmeNome;
    }

    public void setFilmeNome(String filmeNome) {
        this.filmeNome = filmeNome;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public void setDiretorId(String diretorId) {
        this.diretorId = diretorId;
    }

    public String getDiretorNome() {
        return diretorNome;
    }

    public void setDiretorNome(String diretorNome) {
        this.diretorNome = diretorNome;
    }
}
