package com.example.foodexpress.controller;

import com.example.foodexpress.entity.DetalleCarrito;
import com.example.foodexpress.service.DetalleCarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-carritos")
public class DetalleCarritoController {

 private final DetalleCarritoService service;

 public DetalleCarritoController(DetalleCarritoService service) {
  this.service = service;
 }

 @GetMapping
 public List<DetalleCarrito> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<DetalleCarrito> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public DetalleCarrito crear(@RequestBody DetalleCarrito detalle) {
  return service.guardar(detalle);
 }

 @PutMapping("/{id}")
 public ResponseEntity<DetalleCarrito> actualizar(@PathVariable Long id, @RequestBody DetalleCarrito detalle) {
  return service.actualizar(id, detalle)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}