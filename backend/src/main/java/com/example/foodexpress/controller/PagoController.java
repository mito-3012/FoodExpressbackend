package com.example.foodexpress.controller;
import com.example.foodexpress.entity.Pago;
import com.example.foodexpress.repository.PagoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins="http://localhost:5173")
public class PagoController {
 private final PagoRepository repository;
 public PagoController(PagoRepository repository) { this.repository = repository; }
 @GetMapping public List<Pago> listar() { return repository.findAll(); }
 @GetMapping("/{id}") public Pago buscar(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PostMapping public Pago crear(@RequestBody Pago objeto) { return repository.save(objeto); }
 @PutMapping("/{id}") public Pago actualizar(@PathVariable Long id, @RequestBody Pago objeto) { objeto.setIdPago(id); return repository.save(objeto); }
 @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
