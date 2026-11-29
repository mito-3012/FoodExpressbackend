package com.example.foodexpress.service;

import com.example.foodexpress.entity.ProductoIngrediente;
import com.example.foodexpress.repository.ProductoIngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoIngredienteService {

    private final ProductoIngredienteRepository repo;

    public ProductoIngredienteService(ProductoIngredienteRepository repo) {
        this.repo = repo;
    }

    public List<ProductoIngrediente> listar() {
        return repo.findAll();
    }

    public Optional<ProductoIngrediente> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public ProductoIngrediente guardar(ProductoIngrediente productoIngrediente) {
        return repo.save(productoIngrediente);
    }

    public Optional<ProductoIngrediente> actualizar(Long id, ProductoIngrediente productoIngrediente) {
        if (!repo.existsById(id)) return Optional.empty();
        productoIngrediente.setIdProductoIngrediente(id);
        return Optional.of(repo.save(productoIngrediente));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}