package com.espe.pedidos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PedidoRepositoryTest {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Test
    void should_find_pedidos_by_estado() {
        // Arrange: guarda 2 pedidos PENDIENTE y 1 pedido PAGADO
        pedidoRepository.save(new Pedido("Luis", 40.0, "PENDIENTE"));
        pedidoRepository.save(new Pedido("Maria", 25.0, "PENDIENTE"));
        pedidoRepository.save(new Pedido("Carlos", 60.0, "PAGADO"));

        // Act: invoca pedidoRepository.findByEstado("PENDIENTE")
        List<Pedido> resultado = pedidoRepository.findByEstado("PENDIENTE");

        // Assert: verifica que el resultado contenga exactamente 2 pedidos
        assertThat(resultado).hasSize(2);
    }
}
