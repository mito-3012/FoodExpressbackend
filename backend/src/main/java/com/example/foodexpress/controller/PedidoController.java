package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Pedido;
import com.example.foodexpress.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

 private final PedidoService service;

 public PedidoController(PedidoService service) {
  this.service = service;
 }

 @GetMapping
 public List<Pedido> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Pedido> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Pedido crear(@RequestBody Pedido pedido) {
  return service.guardar(pedido);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @RequestBody Pedido pedido) {
  return service.actualizar(id, pedido)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}