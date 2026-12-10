package com.siv.controlador;

import com.siv.modelo.Usuario;
import com.siv.servicio.UsuarioService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST del servicio web de registro e inicio de sesion.
 * Expone los endpoints de la API de autenticacion del SIV.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    // Servicio inyectado automaticamente por Spring
    private final UsuarioService usuarioService;

    /**
     * Constructor con inyeccion de dependencias del servicio.
     */
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Endpoint POST de registro de usuario.
     * URL: POST /api/usuarios/registro
     * Recibe un usuario con nombre de usuario, correo y contrasena.
     */
    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrar(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        // Se intenta registrar el usuario recibido
        if (usuarioService.registrar(usuario)) {
            respuesta.put("mensaje", "Registro exitoso. El usuario fue creado correctamente.");
            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
        } else {
            respuesta.put("error", "El usuario ya existe. Intente con otro nombre de usuario.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta);
        }
    }

    /**
     * Endpoint POST de inicio de sesion.
     * URL: POST /api/usuarios/login
     * Recibe un usuario y una contrasena; si la autenticacion es correcta
     * devuelve un mensaje de autenticacion satisfactoria; en caso contrario,
     * devuelve error en la autenticacion.
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> iniciarSesion(@RequestBody Map<String, String> credenciales) {
        Map<String, String> respuesta = new HashMap<>();

        // Se leen las credenciales enviadas en el cuerpo de la peticion
        String usuario = credenciales.get("usuario");
        String contrasena = credenciales.get("contrasena");

        // Se valida la autenticacion con el servicio
        if (usuarioService.iniciarSesion(usuario, contrasena)) {
            respuesta.put("mensaje", "Autenticación satisfactoria. Bienvenido al sistema SIV.");
            return ResponseEntity.ok(respuesta);
        } else {
            respuesta.put("error", "Error en la autenticación. Usuario o contraseña incorrectos.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(respuesta);
        }
    }
}
