package com.example.foodexpress.service;

import com.example.foodexpress.entity.Pedido;
import com.example.foodexpress.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) {
        this.repo = repo;
    }

    public List<Pedido> listar() {
        return repo.findAll();
    }

    public Optional<Pedido> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    public Pedido guardar(Pedido pedido) {
        return repo.save(pedido);
    }

    public Optional<Pedido> actualizar(Long id, Pedido pedido) {
        if (!repo.existsById(id)) return Optional.empty();
        pedido.setIdPedido(id);
        return Optional.of(repo.save(pedido));
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}