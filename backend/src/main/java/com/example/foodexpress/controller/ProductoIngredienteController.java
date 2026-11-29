package com.example.foodexpress.controller;
import com.example.foodexpress.entity.ProductoIngrediente;
import com.example.foodexpress.repository.ProductoIngredienteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/producto-ingredientes")
@CrossOrigin(origins="http://localhost:5173")
public class ProductoIngredienteController {
 private final ProductoIngredienteRepository repository;
 public ProductoIngredienteController(ProductoIngredienteRepository repository) { this.repository = repository; }
 @GetMapping public List<ProductoIngrediente> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public ProductoIngrediente buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public ProductoIngrediente crear(@RequestBody ProductoIngrediente objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public ProductoIngrediente actualizar(@PathVariable Long id, @RequestBody ProductoIngrediente objeto) { objeto.setIdProductoIngrediente(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
