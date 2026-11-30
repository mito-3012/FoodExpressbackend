package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Usuario;
import com.example.foodexpress.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

 private final UsuarioService service;

 public UsuarioController(UsuarioService service) {
  this.service = service;
 }

 @GetMapping
 public List<Usuario> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Usuario> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Usuario crear(@RequestBody Usuario usuario) {
  return service.guardar(usuario);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
  return service.actualizar(id, usuario)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}