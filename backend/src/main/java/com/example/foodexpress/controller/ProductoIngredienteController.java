package com.example.foodexpress.controller;

import com.example.foodexpress.entity.ProductoIngrediente;
import com.example.foodexpress.service.ProductoIngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producto-ingredientes")
public class ProductoIngredienteController {

 private final ProductoIngredienteService service;

 public ProductoIngredienteController(ProductoIngredienteService service) {
  this.service = service;
 }

 @GetMapping
 public List<ProductoIngrediente> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<ProductoIngrediente> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public ProductoIngrediente crear(@RequestBody ProductoIngrediente productoIngrediente) {
  return service.guardar(productoIngrediente);
 }

 @PutMapping("/{id}")
 public ResponseEntity<ProductoIngrediente> actualizar(@PathVariable Long id, @RequestBody ProductoIngrediente productoIngrediente) {
  return service.actualizar(id, productoIngrediente)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}