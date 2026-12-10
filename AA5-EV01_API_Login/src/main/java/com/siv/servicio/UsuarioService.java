package com.siv.servicio;

import com.siv.modelo.Usuario;
import com.siv.repositorio.UsuarioRepository;
import org.springframework.stereotype.Service;

/**
 * Servicio con la logica de negocio del registro e inicio de sesion
 * de usuarios del sistema SIV.
 */
@Service
public class UsuarioService {

    // Repositorio inyectado automaticamente por Spring
    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor con inyeccion de dependencias del repositorio.
     */
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param usuario datos del usuario a registrar
     * @return true si el registro fue exitoso, false si el usuario ya existe
     */
    public boolean registrar(Usuario usuario) {
        // Si el usuario ya existe, no se permite el registro duplicado
        if (usuarioRepository.findByUsuario(usuario.getUsuario()) != null) {
            return false;
        }
        usuarioRepository.save(usuario);
        return true;
    }

    /**
     * Valida el inicio de sesion de un usuario.
     * La autenticacion es correcta si el usuario existe y la contrasena coincide.
     *
     * @param usuario    nombre de usuario recibido del servicio web
     * @param contrasena contrasena recibida del servicio web
     * @return true si la autenticacion es satisfactoria, false en caso contrario
     */
    public boolean iniciarSesion(String usuario, String contrasena) {
        Usuario usuarioEncontrado = usuarioRepository.findByUsuario(usuario);

        // Se valida que el usuario exista y que la contrasena sea correcta
        return usuarioEncontrado != null && usuarioEncontrado.getContrasena().equals(contrasena);
    }
}
