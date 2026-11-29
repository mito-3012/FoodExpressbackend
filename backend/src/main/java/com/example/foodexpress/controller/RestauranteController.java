package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Restaurante;
import com.example.foodexpress.repository.RestauranteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/restaurantes")
@CrossOrigin(origins="http://localhost:5173")
public class RestauranteController {
 private final RestauranteRepository repository;
 public RestauranteController(RestauranteRepository repository) { this.repository = repository; }
 @GetMapping public List<Restaurante> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Restaurante buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Restaurante crear(@RequestBody Restaurante objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Restaurante actualizar(@PathVariable Long id, @RequestBody Restaurante objeto) { objeto.setIdRestaurante(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
