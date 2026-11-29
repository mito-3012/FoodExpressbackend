package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Categoria;
import com.example.foodexpress.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins="http://localhost:5173")
public class CategoriaController {
 private final CategoriaRepository repository;
 public CategoriaController(CategoriaRepository repository) { this.repository = repository; }
 @GetMapping public List<Categoria> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Categoria buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Categoria crear(@RequestBody Categoria objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Categoria actualizar(@PathVariable Long id, @RequestBody Categoria objeto) { objeto.setIdCategoria(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
