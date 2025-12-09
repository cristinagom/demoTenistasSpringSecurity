package org.iesteis.demo.rest.pedidos.services;

import org.iesteis.demo.rest.pedidos.models.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PedidosService {
    Page<Pedido> findAll(Pageable pageable);

    Pedido findById(UUID idPedido);

    Page<Pedido> findByIdUsuario(Long idUsuario, Pageable pageable);

    Pedido save(Pedido pedido);

    void delete(UUID idPedido);

    Pedido update(UUID idPedido, Pedido pedido);
}

