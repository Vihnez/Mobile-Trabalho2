package br.ufpr.oscar.dto;

public class LoginResponse {
    private Long usuarioId;
    private String login;
    private Integer token;
    private boolean jaVotou;
    private String filmeId;
    private String filmeNome;
    private String diretorId;
    private String diretorNome;

    public LoginResponse(
        Long usuarioId,
        String login,
        Integer token,
        boolean jaVotou,
        String filmeId,
        String filmeNome,
        String diretorId,
        String diretorNome
    ) {
        this.usuarioId = usuarioId;
        this.login = login;
        this.token = token;
        this.jaVotou = jaVotou;
        this.filmeId = filmeId;
        this.filmeNome = filmeNome;
        this.diretorId = diretorId;
        this.diretorNome = diretorNome;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getLogin() {
        return login;
    }

    public Integer getToken() {
        return token;
    }

    public boolean isJaVotou() {
        return jaVotou;
    }

    public String getFilmeId() {
        return filmeId;
    }

    public String getFilmeNome() {
        return filmeNome;
    }

    public String getDiretorId() {
        return diretorId;
    }

    public String getDiretorNome() {
        return diretorNome;
    }
}
