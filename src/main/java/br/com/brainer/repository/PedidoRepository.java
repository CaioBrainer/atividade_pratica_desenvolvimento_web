package br.com.brainer.repository;

import br.com.brainer.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Transactional
    @Query("DELETE FROM Pedido p WHERE p.cliente.id = :clienteId")
    void deleteByClienteId(@Param("clienteId") Long clienteId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Transactional
    @Query("DELETE FROM Pedido p WHERE p.produto.id = :produtoId")
    void deleteByProdutoId(@Param("produtoId") Long produtoId);
}
