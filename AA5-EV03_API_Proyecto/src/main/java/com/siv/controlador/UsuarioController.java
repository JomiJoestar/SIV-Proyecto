package com.siv.controlador;

import com.siv.modelo.Usuario;
import com.siv.repositorio.UsuarioRepository;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web (API) del modulo de usuarios del proyecto SIV.
 * Expone los endpoints de registro e inicio de sesion.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    // Repositorio inyectado automaticamente por Spring
    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor con inyeccion de dependencias.
     */
    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Servicio: registro de un nuevo usuario.
     * URL: POST /api/usuarios/registro
     */
    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrar(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        // Si el usuario ya existe, no se permite el registro
        if (usuarioRepository.findByUsuario(usuario.getUsuario()) != null) {
            respuesta.put("error", "El usuario ya existe.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta);
        }

        usuarioRepository.save(usuario);
        respuesta.put("mensaje", "Registro exitoso.");
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    /**
     * Servicio: inicio de sesion de un usuario.
     * URL: POST /api/usuarios/login
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> iniciarSesion(@RequestBody Map<String, String> credenciales) {
        Map<String, String> respuesta = new HashMap<>();

        // Se leen las credenciales enviadas en la peticion
        String usuario = credenciales.get("usuario");
        String contrasena = credenciales.get("contrasena");

        // Se valida la autenticacion
        Usuario usuarioEncontrado = usuarioRepository.findByUsuario(usuario);
        if (usuarioEncontrado != null && usuarioEncontrado.getContrasena().equals(contrasena)) {
            respuesta.put("mensaje", "Autenticación satisfactoria.");
            return ResponseEntity.ok(respuesta);
        }

        respuesta.put("error", "Error en la autenticación.");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(respuesta);
    }
}
