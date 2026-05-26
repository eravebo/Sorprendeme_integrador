package com.sorprendeme.backend.controller;

import com.sorprendeme.backend.model.Pedido;
import com.sorprendeme.backend.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    /** POST /api/pedidos — crea un pedido nuevo */
    @PostMapping
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido pedido) {
        Pedido nuevo = pedidoService.crearPedido(pedido);
        return ResponseEntity.ok(nuevo);
    }

    /** GET /api/pedidos — retorna todos los pedidos */
    @GetMapping
    public List<Pedido> obtenerTodos() {
        return pedidoService.obtenerTodos();
    }

    /** PUT /api/pedidos/{id}/estado — cambia el estado de un pedido
     *  Valores válidos: pendiente, en_produccion, enviado, cancelado
     *  Body: { "estado": "enviado" }
     */
    @PutMapping("/{id}/estado")
    public ResponseEntity<Pedido> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String estado = body.get("estado");
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, estado));
    }

    /** DELETE /api/pedidos/{id} — elimina un pedido */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}
