package com.example.foodexpress.service;

import com.example.foodexpress.entity.Ingrediente;
import com.example.foodexpress.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IngredienteService {

    private final IngredienteRepository repo;

    public IngredienteService(IngredienteRepository repo) {
        this.repo = repo;
    }

    public List<Ingrediente> listar() {
        return repo.findAll();
    }

    public Optional<Ingrediente> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Ingrediente guardar(Ingrediente ingrediente) {
        return repo.save(ingrediente);
    }

    public Optional<Ingrediente> actualizar(Long id, Ingrediente ingrediente) {
        if (!repo.existsById(id)) return Optional.empty();
        ingrediente.setIdIngrediente(id);
        return Optional.of(repo.save(ingrediente));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}