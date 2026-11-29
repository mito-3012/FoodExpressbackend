package com.example.foodexpress.service;

import com.example.foodexpress.entity.Usuario;
import com.example.foodexpress.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Optional<Usuario> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Usuario guardar(Usuario usuario) {
        return repo.save(usuario);
    }

    public Optional<Usuario> actualizar(Long id, Usuario usuario) {
        if (!repo.existsById(id)) return Optional.empty();
        usuario.setIdUsuario(id);
        return Optional.of(repo.save(usuario));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}