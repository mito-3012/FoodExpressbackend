package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Carrito;
import com.example.foodexpress.repository.CarritoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/carritos")
@CrossOrigin(origins="http://localhost:5173")
public class CarritoController {
 private final CarritoRepository repository;
 public CarritoController(CarritoRepository repository) { this.repository = repository; }
 @GetMapping public List<Carrito> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Carrito buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Carrito crear(@RequestBody Carrito objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Carrito actualizar(@PathVariable Long id, @RequestBody Carrito objeto) { objeto.setIdCarrito(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
