package com.sorprendeme.backend.controller;

import com.sorprendeme.backend.model.Producto;
import com.sorprendeme.backend.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /** GET /api/productos — retorna todos los productos activos, opcionalmente filtrados por categoría */
    @GetMapping(produces = "application/json;charset=UTF-8")
    public List<Producto> obtenerProductos(
            @RequestParam(required = false) String categoria) {
        if (categoria != null && !categoria.isEmpty()) {
            return productoService.obtenerPorCategoria(categoria);
        }
        return productoService.obtenerTodos();
    }

    /** POST /api/productos — crea un producto nuevo */
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto guardado = productoService.guardar(producto);
        return ResponseEntity.ok(guardado);
    }

    /** DELETE /api/productos/{id} — desactiva un producto (no lo borra físicamente) */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarProducto(@PathVariable Long id) {
        productoService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
