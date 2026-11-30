package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Restaurante;
import com.example.foodexpress.service.RestauranteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurantes")
public class RestauranteController {

 private final RestauranteService service;

 public RestauranteController(RestauranteService service) {
  this.service = service;
 }

 @GetMapping
 public List<Restaurante> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Restaurante> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Restaurante crear(@RequestBody Restaurante restaurante) {
  return service.guardar(restaurante);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Restaurante> actualizar(@PathVariable Long id, @RequestBody Restaurante restaurante) {
  return service.actualizar(id, restaurante)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}