package br.ufpr.oscar.controller;

import br.ufpr.oscar.dto.ApiMessageResponse;
import br.ufpr.oscar.dto.VotoRequest;
import br.ufpr.oscar.model.Usuario;
import br.ufpr.oscar.model.Voto;
import br.ufpr.oscar.repository.UsuarioRepository;
import br.ufpr.oscar.repository.VotoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class VotoController {

    private final UsuarioRepository usuarioRepository;
    private final VotoRepository votoRepository;

    public VotoController(UsuarioRepository usuarioRepository, VotoRepository votoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.votoRepository = votoRepository;
    }

    @PostMapping("/voto")
    public ResponseEntity<ApiMessageResponse> registrarVoto(@RequestBody VotoRequest request) {
        if (request == null
            || request.getUsuarioId() == null
            || request.getToken() == null
            || isBlank(request.getFilmeId())
            || isBlank(request.getFilmeNome())
            || isBlank(request.getDiretorId())
            || isBlank(request.getDiretorNome())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiMessageResponse(false, "Dados do voto ou token incompletos."));
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findById(request.getUsuarioId());
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiMessageResponse(false, "Usuário não encontrado."));
        }

        Usuario usuario = usuarioOpt.get();
        if (usuario.getToken() == null || !usuario.getToken().equals(request.getToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiMessageResponse(false, "Token inválido para este usuário."));
        }

        if (votoRepository.existsByUsuarioId(usuario.getId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiMessageResponse(false, "Este usuário já registrou seu voto."));
        }

        Voto voto = new Voto(
            usuario,
            request.getFilmeId().trim(),
            request.getFilmeNome().trim(),
            request.getDiretorId().trim(),
            request.getDiretorNome().trim()
        );
        votoRepository.save(voto);

        return ResponseEntity.ok(new ApiMessageResponse(true, "Voto registrado com sucesso!"));
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
