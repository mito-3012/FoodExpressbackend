package com.example.foodexpress.service;

import com.example.foodexpress.entity.DetallePedido;
import com.example.foodexpress.entity.Direccion;
import com.example.foodexpress.entity.Pago;
import com.example.foodexpress.entity.Pedido;
import com.example.foodexpress.entity.Usuario;
import com.example.foodexpress.repository.DetallePedidoRepository;
import com.example.foodexpress.repository.DireccionRepository;
import com.example.foodexpress.repository.PagoRepository;
import com.example.foodexpress.repository.PedidoRepository;
import com.example.foodexpress.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final PagoRepository pagoRepository;
    private final DireccionRepository direccionRepository;

    public UsuarioService(
            UsuarioRepository repository,
            PedidoRepository pedidoRepository,
            DetallePedidoRepository detallePedidoRepository,
            PagoRepository pagoRepository,
            DireccionRepository direccionRepository) {
        this.repository = repository;
        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.pagoRepository = pagoRepository;
        this.direccionRepository = direccionRepository;
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Optional<Usuario> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Usuario guardar(Usuario usuario) {
        return repository.save(usuario);
    }

    public Optional<Usuario> actualizar(Long id, Usuario usuario) {
        return repository.findById(id).map(existente -> {
            usuario.setIdUsuario(id);
            return repository.save(usuario);
        });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        List<Pedido> pedidosUsuario = pedidoRepository.findAll()
                .stream()
                .filter(p -> id.equals(p.getIdUsuario()))
                .toList();

        Set<Long> idsPedidos = pedidosUsuario.stream()
                .map(Pedido::getIdPedido)
                .collect(Collectors.toSet());

        if (!idsPedidos.isEmpty()) {
            List<Pago> pagosUsuario = pagoRepository.findAll()
                    .stream()
                    .filter(pg -> idsPedidos.contains(pg.getIdPedido()))
                    .toList();
            pagoRepository.deleteAll(pagosUsuario);

            List<DetallePedido> detallesUsuario = detallePedidoRepository.findAll()
                    .stream()
                    .filter(d -> idsPedidos.contains(d.getIdPedido()))
                    .toList();
            detallePedidoRepository.deleteAll(detallesUsuario);

            pedidoRepository.deleteAll(pedidosUsuario);
        }

        List<Direccion> direccionesUsuario = direccionRepository.findAll()
                .stream()
                .filter(dir -> id.equals(dir.getIdUsuario()))
                .toList();
        direccionRepository.deleteAll(direccionesUsuario);

        repository.deleteById(id);
        return true;
    }
}