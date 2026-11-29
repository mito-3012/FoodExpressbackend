package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Ingrediente;
import com.example.foodexpress.repository.IngredienteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/ingredientes")
@CrossOrigin(origins="http://localhost:5173")
public class IngredienteController {
 private final IngredienteRepository repository;
 public IngredienteController(IngredienteRepository repository) { this.repository = repository; }
 @GetMapping public List<Ingrediente> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Ingrediente buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Ingrediente crear(@RequestBody Ingrediente objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Ingrediente actualizar(@PathVariable Long id, @RequestBody Ingrediente objeto) { objeto.setIdIngrediente(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
