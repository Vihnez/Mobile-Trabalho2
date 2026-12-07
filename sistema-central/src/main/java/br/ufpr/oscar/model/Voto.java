package br.ufpr.oscar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "votos")
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "filme_id", nullable = false, length = 50)
    private String filmeId;

    @Column(name = "filme_nome", nullable = false, length = 150)
    private String filmeNome;

    @Column(name = "diretor_id", nullable = false, length = 50)
    private String diretorId;

    @Column(name = "diretor_nome", nullable = false, length = 150)
    private String diretorNome;

    public Voto() {
    }

    public Voto(Usuario usuario, String filmeId, String filmeNome, String diretorId, String diretorNome) {
        this.usuario = usuario;
        this.filmeId = filmeId;
        this.filmeNome = filmeNome;
        this.diretorId = diretorId;
        this.diretorNome = diretorNome;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
