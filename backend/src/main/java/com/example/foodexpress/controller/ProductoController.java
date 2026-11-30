package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Producto;
import com.example.foodexpress.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

 private final ProductoService service;

 public ProductoController(ProductoService service) {
  this.service = service;
 }

 @GetMapping
 public List<Producto> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Producto> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Producto crear(@RequestBody Producto producto) {
  return service.guardar(producto);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
  return service.actualizar(id, producto)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}