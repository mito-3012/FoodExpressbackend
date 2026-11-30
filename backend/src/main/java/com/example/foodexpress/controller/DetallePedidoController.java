package com.example.foodexpress.controller;

import com.example.foodexpress.entity.DetallePedido;
import com.example.foodexpress.service.DetallePedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-pedidos")
public class DetallePedidoController {

 private final DetallePedidoService service;

 public DetallePedidoController(DetallePedidoService service) {
  this.service = service;
 }

 @GetMapping
 public List<DetallePedido> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<DetallePedido> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public DetallePedido crear(@RequestBody DetallePedido detalle) {
  return service.guardar(detalle);
 }

 @PutMapping("/{id}")
 public ResponseEntity<DetallePedido> actualizar(@PathVariable Long id, @RequestBody DetallePedido detalle) {
  return service.actualizar(id, detalle)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}