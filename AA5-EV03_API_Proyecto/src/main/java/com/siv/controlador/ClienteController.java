package com.siv.controlador;

import com.siv.modelo.Cliente;
import com.siv.repositorio.ClienteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web (API) del modulo de clientes del proyecto SIV.
 * Expone los endpoints CRUD de clientes.
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    // Repositorio inyectado automaticamente por Spring
    private final ClienteRepository clienteRepository;

    /**
     * Constructor con inyeccion de dependencias.
     */
    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /**
     * Servicio: listar todos los clientes.
     * URL: GET /api/clientes
     */
    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    /**
     * Servicio: consultar un cliente por su id.
     * URL: GET /api/clientes/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> consultarCliente(@PathVariable int id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Servicio: registrar un nuevo cliente.
     * URL: POST /api/clientes
     */
    @PostMapping
    public ResponseEntity<Cliente> insertarCliente(@RequestBody Cliente cliente) {
        Cliente nuevoCliente = clienteRepository.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    /**
     * Servicio: actualizar un cliente existente.
     * URL: PUT /api/clientes/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable int id,
                                                     @RequestBody Cliente clienteActualizado) {
        // Se valida que el cliente exista antes de actualizar
        Optional<Cliente> clienteExistente = clienteRepository.findById(id);
        if (clienteExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Cliente cliente = clienteExistente.get();
        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellido(clienteActualizado.getApellido());
        cliente.setDocumento(clienteActualizado.getDocumento());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setCorreo(clienteActualizado.getCorreo());
        return ResponseEntity.ok(clienteRepository.save(cliente));
    }

    /**
     * Servicio: eliminar un cliente por su id.
     * URL: DELETE /api/clientes/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable int id) {
        // Se valida que el cliente exista antes de eliminar
        if (!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        clienteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
