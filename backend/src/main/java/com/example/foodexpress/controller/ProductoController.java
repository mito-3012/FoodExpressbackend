package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Producto;
import com.example.foodexpress.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins="http://localhost:5173")
public class ProductoController {
 private final ProductoRepository repository;
 public ProductoController(ProductoRepository repository) { this.repository = repository; }
 @GetMapping public List<Producto> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Producto buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Producto crear(@RequestBody Producto objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Producto actualizar(@PathVariable Long id, @RequestBody Producto objeto) { objeto.setIdProducto(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
