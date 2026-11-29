package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Direccion;
import com.example.foodexpress.repository.DireccionRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/direcciones")
@CrossOrigin(origins="http://localhost:5173")
public class DireccionController {
 private final DireccionRepository repository;
 public DireccionController(DireccionRepository repository) { this.repository = repository; }
 @GetMapping public List<Direccion> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Direccion buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Direccion crear(@RequestBody Direccion objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Direccion actualizar(@PathVariable Long id, @RequestBody Direccion objeto) { objeto.setIdDireccion(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
