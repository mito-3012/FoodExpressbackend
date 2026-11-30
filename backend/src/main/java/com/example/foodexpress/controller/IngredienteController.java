package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Ingrediente;
import com.example.foodexpress.service.IngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {

 private final IngredienteService service;

 public IngredienteController(IngredienteService service) {
  this.service = service;
 }

 @GetMapping
 public List<Ingrediente> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Ingrediente> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Ingrediente crear(@RequestBody Ingrediente ingrediente) {
  return service.guardar(ingrediente);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Ingrediente> actualizar(@PathVariable Long id, @RequestBody Ingrediente ingrediente) {
  return service.actualizar(id, ingrediente)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}