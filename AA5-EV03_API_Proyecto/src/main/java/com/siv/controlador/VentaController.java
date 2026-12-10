package com.siv.controlador;

import com.siv.modelo.Producto;
import com.siv.modelo.Venta;
import com.siv.repositorio.ProductoRepository;
import com.siv.repositorio.VentaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web (API) del modulo de ventas del proyecto SIV.
 * Permite registrar ventas, consultarlas y listarlas.
 */
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    // Repositorios inyectados automaticamente por Spring
    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    /**
     * Constructor con inyeccion de dependencias.
     */
    public VentaController(VentaRepository ventaRepository,
                           ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
    }

    /**
     * Servicio: registrar una nueva venta.
     * El total se calcula multiplicando el precio del producto por la cantidad.
     * URL: POST /api/ventas
     */
    @PostMapping
    public ResponseEntity<?> registrarVenta(@RequestBody Venta venta) {
        // Se busca el producto para calcular el total de la venta
        Optional<Producto> producto = productoRepository.findById(venta.getIdProducto());
        if (producto.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El producto indicado no existe.");
        }

        // Se valida que haya suficiente cantidad en inventario
        if (producto.get().getCantidad() < venta.getCantidad()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Cantidad insuficiente en inventario.");
        }

        // Se calcula el total de la venta y se asigna la fecha actual
        venta.setTotal(producto.get().getPrecio() * venta.getCantidad());
        venta.setFechaVenta(LocalDate.now());

        // Se descuenta la cantidad vendida del inventario
        producto.get().setCantidad(producto.get().getCantidad() - venta.getCantidad());
        productoRepository.save(producto.get());

        Venta nuevaVenta = ventaRepository.save(venta);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaVenta);
    }

    /**
     * Servicio: listar todas las ventas registradas.
     * URL: GET /api/ventas
     */
    @GetMapping
    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    /**
     * Servicio: consultar una venta por su id.
     * URL: GET /api/ventas/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Venta> consultarVenta(@PathVariable int id) {
        Optional<Venta> venta = ventaRepository.findById(id);
        return venta.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
