package com.example.foodexpress.service;

import com.example.foodexpress.entity.Categoria;
import com.example.foodexpress.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    public List<Categoria> listar() {
        return repo.findAll();
    }

    public Optional<Categoria> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Categoria guardar(Categoria categoria) {
        return repo.save(categoria);
    }

    public Optional<Categoria> actualizar(Long id, Categoria categoria) {
        if (!repo.existsById(id)) return Optional.empty();
        categoria.setIdCategoria(id);
        return Optional.of(repo.save(categoria));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}