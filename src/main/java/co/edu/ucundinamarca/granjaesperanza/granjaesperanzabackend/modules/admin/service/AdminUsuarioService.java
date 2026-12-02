package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.model.dto.AdminUsuarioRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.model.dto.AdminUsuarioResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.model.entity.AdminUsuarioEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.model.mapper.AdminUsuarioMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.admin.repository.AdminUsuarioJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.shared.exception.RecursoNoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUsuarioService {

    private final AdminUsuarioJpaRepository adminUsuarioJpaRepository;
    private final AdminUsuarioMapper adminUsuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AdminUsuarioResponse crearAdminUsuario(AdminUsuarioRequest request) {
        String usuarioNormalizado = normalizarUsuario(request.usuario());

        if (adminUsuarioJpaRepository.existsByUsuario(usuarioNormalizado)) {
            throw new RuntimeException("Ya existe un administrador con el usuario: " + usuarioNormalizado);
        }

        AdminUsuarioEntity entity = adminUsuarioMapper.toEntity(request);
        entity.setUsuario(usuarioNormalizado);
        entity.setPassword(passwordEncoder.encode(request.password()));

        AdminUsuarioEntity guardado = adminUsuarioJpaRepository.save(entity);
        return adminUsuarioMapper.toResponse(guardado);
    }

    public AdminUsuarioResponse consultarAdminUsuario(Integer id) {
        AdminUsuarioEntity entity = adminUsuarioJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Administrador no encontrado con ID: " + id));
        return adminUsuarioMapper.toResponse(entity);
    }

    public List<AdminUsuarioResponse> obtenerTodosLosAdminUsuarios() {
        return adminUsuarioJpaRepository.findAll().stream()
                .map(adminUsuarioMapper::toResponse)
                .toList();
    }

    @Transactional
    public AdminUsuarioResponse actualizarAdminUsuario(Integer id, AdminUsuarioRequest request) {
        AdminUsuarioEntity existente = adminUsuarioJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Administrador no encontrado con ID: " + id));

        String usuarioNormalizado = normalizarUsuario(request.usuario());

        adminUsuarioJpaRepository.findByUsuario(usuarioNormalizado)
                .filter(otro -> !otro.getId().equals(id))
                .ifPresent(otro -> {
                    throw new RuntimeException("Ya existe otro administrador con el usuario: " + usuarioNormalizado);
                });

        adminUsuarioMapper.updateEntityFromRequest(request, existente);
        existente.setUsuario(usuarioNormalizado);
        if (request.password() != null && !request.password().isBlank()) {
            existente.setPassword(passwordEncoder.encode(request.password()));
        }

        AdminUsuarioEntity actualizado = adminUsuarioJpaRepository.save(existente);
        return adminUsuarioMapper.toResponse(actualizado);
    }

    @Transactional
    public void eliminarAdminUsuario(Integer id) {
        AdminUsuarioEntity existente = adminUsuarioJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Administrador no encontrado con ID: " + id));
        adminUsuarioJpaRepository.delete(existente);
    }

    public AdminUsuarioResponse login(AdminUsuarioRequest request) {
        String usuarioNormalizado = normalizarUsuario(request.usuario());

        AdminUsuarioEntity admin = adminUsuarioJpaRepository.findByUsuario(usuarioNormalizado)
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (admin.getPassword() == null || !passwordEncoder.matches(request.password(), admin.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        return adminUsuarioMapper.toResponse(admin);
    }

    private String normalizarUsuario(String usuario) {
        return usuario == null ? null : usuario.trim();
    }
}