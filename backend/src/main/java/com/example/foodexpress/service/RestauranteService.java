package com.example.foodexpress.service;

import com.example.foodexpress.entity.Restaurante;
import com.example.foodexpress.repository.RestauranteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestauranteService {

    private final RestauranteRepository repo;

    public RestauranteService(RestauranteRepository repo) {
        this.repo = repo;
    }

    public List<Restaurante> listar() {
        return repo.findAll();
    }

    public Optional<Restaurante> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Restaurante guardar(Restaurante restaurante) {
        return repo.save(restaurante);
    }

    public Optional<Restaurante> actualizar(Long id, Restaurante restaurante) {
        if (!repo.existsById(id)) return Optional.empty();
        restaurante.setIdRestaurante(id);
        return Optional.of(repo.save(restaurante));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}