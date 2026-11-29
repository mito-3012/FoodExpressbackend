package com.example.foodexpress.service;

import com.example.foodexpress.entity.Direccion;
import com.example.foodexpress.repository.DireccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DireccionService {

    private final DireccionRepository repo;

    public DireccionService(DireccionRepository repo) {
        this.repo = repo;
    }

    public List<Direccion> listar() {
        return repo.findAll();
    }

    public Optional<Direccion> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Direccion guardar(Direccion direccion) {
        return repo.save(direccion);
    }

    public Optional<Direccion> actualizar(Long id, Direccion direccion) {
        if (!repo.existsById(id)) return Optional.empty();
        direccion.setIdDireccion(id);
        return Optional.of(repo.save(direccion));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}