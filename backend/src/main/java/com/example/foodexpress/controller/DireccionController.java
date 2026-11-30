package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Direccion;
import com.example.foodexpress.service.DireccionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionController {

 private final DireccionService service;

 public DireccionController(DireccionService service) {
  this.service = service;
 }

 @GetMapping
 public List<Direccion> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Direccion> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Direccion crear(@RequestBody Direccion direccion) {
  return service.guardar(direccion);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Direccion> actualizar(@PathVariable Long id, @RequestBody Direccion direccion) {
  return service.actualizar(id, direccion)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}