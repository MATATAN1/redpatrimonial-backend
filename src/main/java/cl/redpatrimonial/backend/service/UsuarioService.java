package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.LoginRequest;
import cl.redpatrimonial.backend.dto.RegistroRequest;
import cl.redpatrimonial.backend.dto.UsuarioResponse;
import cl.redpatrimonial.backend.exception.ConflictoException;
import cl.redpatrimonial.backend.exception.CredencialesInvalidasException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.UsuarioMapper;
import cl.redpatrimonial.backend.model.Usuario;
import cl.redpatrimonial.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return usuarioMapper.toResponseList(usuarioRepository.findAll());
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return usuarioMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public UsuarioResponse registrar(RegistroRequest request) {
        String mail = normalizarMail(request.getMail());
        if (usuarioRepository.existsByMail(mail)) {
            throw new ConflictoException("Ya existe un usuario con el correo " + mail);
        }
        Usuario usuario = usuarioMapper.toModel(request);
        usuario.setNombre(request.getNombre().trim());
        usuario.setMail(mail);
        usuario.setPass(passwordEncoder.encode(request.getPass()));
        if (usuario.getRol() == null) {
            usuario.setRol("TURISTA");
        }
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByMail(normalizarMail(request.getMail()))
                .orElseThrow(CredencialesInvalidasException::new);
        if (!passwordEncoder.matches(request.getPass(), usuario.getPass())) {
            throw new CredencialesInvalidasException();
        }
        return usuarioMapper.toResponse(usuario);
    }

    @Transactional
    public void eliminar(Long id) {
        usuarioRepository.delete(buscarEntidad(id));
    }

    private Usuario buscarEntidad(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el usuario", id));
    }

    private String normalizarMail(String mail) {
        return mail.trim().toLowerCase();
    }
}
