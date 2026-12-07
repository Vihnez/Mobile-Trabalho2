package br.ufpr.oscar.controller;

import br.ufpr.oscar.dto.ApiMessageResponse;
import br.ufpr.oscar.dto.LoginRequest;
import br.ufpr.oscar.dto.LoginResponse;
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
import java.util.Random;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final VotoRepository votoRepository;
    private final Random random = new Random();

    public AuthController(UsuarioRepository usuarioRepository, VotoRepository votoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.votoRepository = votoRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request == null || isBlank(request.getLogin()) || isBlank(request.getSenha())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiMessageResponse(false, "Login e senha são obrigatórios."));
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByLogin(request.getLogin().trim());
        if (usuarioOpt.isEmpty() || !usuarioOpt.get().getSenha().equals(request.getSenha())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ApiMessageResponse(false, "Login ou senha inválidos."));
        }

        Usuario usuario = usuarioOpt.get();
        int novoToken = gerarTokenUnico(usuario.getToken());
        usuario.setToken(novoToken);
        usuarioRepository.save(usuario);

        Optional<Voto> votoOpt = votoRepository.findByUsuarioId(usuario.getId());
        if (votoOpt.isPresent()) {
            Voto voto = votoOpt.get();
            return ResponseEntity.ok(new LoginResponse(
                usuario.getId(),
                usuario.getLogin(),
                novoToken,
                true,
                voto.getFilmeId(),
                voto.getFilmeNome(),
                voto.getDiretorId(),
                voto.getDiretorNome()
            ));
        }

        return ResponseEntity.ok(new LoginResponse(
            usuario.getId(),
            usuario.getLogin(),
            novoToken,
            false,
            null,
            null,
            null,
            null
        ));
    }

    private int gerarTokenUnico(Integer tokenAtual) {
        int candidato;
        int tentativas = 0;
        do {
            candidato = random.nextInt(101); // 0 a 100 inclusive
            tentativas++;
        } while ((usuarioRepository.existsByToken(candidato) && !Integer.valueOf(candidato).equals(tokenAtual))
            && tentativas < 200);
        return candidato;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
