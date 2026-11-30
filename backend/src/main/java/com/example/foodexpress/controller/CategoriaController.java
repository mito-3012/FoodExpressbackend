package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Categoria;
import com.example.foodexpress.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

 private final CategoriaService service;

 public CategoriaController(CategoriaService service) {
  this.service = service;
 }

 @GetMapping
 public List<Categoria> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Categoria> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Categoria crear(@RequestBody Categoria categoria) {
  return service.guardar(categoria);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Categoria> actualizar(@PathVariable Long id, @RequestBody Categoria categoria) {
  return service.actualizar(id, categoria)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}