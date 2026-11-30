package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Carrito;
import com.example.foodexpress.service.CarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
public class CarritoController {

 private final CarritoService service;

 public CarritoController(CarritoService service) {
  this.service = service;
 }

 @GetMapping
 public List<Carrito> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Carrito> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Carrito crear(@RequestBody Carrito carrito) {
  return service.guardar(carrito);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Carrito> actualizar(@PathVariable Long id, @RequestBody Carrito carrito) {
  return service.actualizar(id, carrito)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}