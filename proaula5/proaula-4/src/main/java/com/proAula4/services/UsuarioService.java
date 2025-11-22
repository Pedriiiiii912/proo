package com.proAula4.services;

import com.proAula4.model.Rol;
import com.proAula4.model.Usuario;
import com.proAula4.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importación necesaria para @Transactional

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario obtenerUsuarioPorId(String id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        return usuario.orElse(null);
    }

    @Transactional // Asegura que la operación de persistencia se ejecute correctamente
    public Usuario guardarUsuario(Usuario usuarioActualizado) {

        if (usuarioActualizado.getId() != null) {
            Usuario usuarioExistente = obtenerUsuarioPorId(usuarioActualizado.getId());

            if (usuarioExistente != null) {

                // 1. PRESERVAR ROLES: Copiar los roles existentes al objeto actualizado.
                usuarioActualizado.setRoles(usuarioExistente.getRoles());

                // 2. PRESERVAR CONTRASEÑA: Si la contraseña no fue modificada, mantener la cifrada.
                if (usuarioActualizado.getPassword() == null || usuarioActualizado.getPassword().isEmpty()) {
                    usuarioActualizado.setPassword(usuarioExistente.getPassword());
                }
            } else {
                throw new RuntimeException("Error: No se encontró el usuario existente para actualizar con ID: " + usuarioActualizado.getId());
            }
        }

        // Cifrar la contraseña si es una contraseña nueva o modificada (no cifrada).
        if (!usuarioActualizado.getPassword().startsWith("$2a$")) {
            usuarioActualizado.setPassword(passwordEncoder.encode(usuarioActualizado.getPassword()));
        }

        return usuarioRepository.save(usuarioActualizado);
    }

    public Usuario crearUsuarioAdmin(String nombre, String apellido, String correo, String password) {

        if (usuarioRepository.existsByCorreo(correo)) {
            return null;
        }

        Rol rolAdmin = new Rol("ADMIN");

        Usuario admin = new Usuario();
        admin.setNombre(nombre);
        admin.setApellido(apellido);
        admin.setCorreo(correo);
        admin.setPassword(passwordEncoder.encode(password));
        admin.setRoles(Arrays.asList(rolAdmin));

        return usuarioRepository.save(admin);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo);
    }

    public boolean existePorCorreo(String correo) {
        return usuarioRepository.existsByCorreo(correo);
    }

    public void eliminar(String id) {
        usuarioRepository.deleteById(id);
    }
}