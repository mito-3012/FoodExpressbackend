package com.example.foodexpress.controller;

import com.example.foodexpress.entity.Pago;
import com.example.foodexpress.service.PagoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

 private final PagoService service;

 public PagoController(PagoService service) {
  this.service = service;
 }

 @GetMapping
 public List<Pago> listar() {
  return service.listar();
 }

 @GetMapping("/{id}")
 public ResponseEntity<Pago> obtener(@PathVariable Long id) {
  return service.obtenerPorId(id)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public ResponseEntity<?> crear(@RequestBody Pago pago) {
  try {
   return ResponseEntity.ok(service.registrarPagoTarjeta(pago));
  } catch (IllegalArgumentException e) {
   return ResponseEntity.badRequest().body(e.getMessage());
  }
 }

 @PutMapping("/{id}")
 public ResponseEntity<Pago> actualizar(@PathVariable Long id, @RequestBody Pago pago) {
  return service.actualizar(id, pago)
          .map(ResponseEntity::ok)
          .orElse(ResponseEntity.notFound().build());
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> eliminar(@PathVariable Long id) {
  return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
 }
}