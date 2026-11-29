package com.example.foodexpress.controller;
import com.example.foodexpress.entity.DetalleCarrito;
import com.example.foodexpress.repository.DetalleCarritoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/detalle-carritos")
@CrossOrigin(origins="http://localhost:5173")
public class DetalleCarritoController {
 private final DetalleCarritoRepository repository;
 public DetalleCarritoController(DetalleCarritoRepository repository) { this.repository = repository; }
 @GetMapping public List<DetalleCarrito> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public DetalleCarrito buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public DetalleCarrito crear(@RequestBody DetalleCarrito objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public DetalleCarrito actualizar(@PathVariable Long id, @RequestBody DetalleCarrito objeto) { objeto.setIdDetalleCarrito(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
