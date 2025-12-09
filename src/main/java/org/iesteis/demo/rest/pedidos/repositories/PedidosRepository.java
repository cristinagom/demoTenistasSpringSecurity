package org.iesteis.demo.rest.pedidos.repositories;

import org.iesteis.demo.rest.pedidos.models.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PedidosRepository extends JpaRepository<Pedido, UUID> {
    Page<Pedido> findByIdUsuario(Long idUsuario, Pageable pageable);

    // Solo queremos el id del pedido dado el id del usuario
    List<Pedido> findPedidosIdsByIdUsuario(Long idUsuario);

    // existe un producto con el mismo id de Usuario
    boolean existsByIdUsuario(Long idUsuario);
}
