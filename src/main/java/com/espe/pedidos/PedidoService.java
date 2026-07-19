package com.espe.pedidos;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> obtenerPorEstado(String estado) {
        return pedidoRepository.findByEstado(estado);
    }

    // Resultado del ciclo TDD de la Actividad 2 (Lab 2)
   // public Pedido crearPedido(Pedido pedido) {
     //   return pedidoRepository.save(pedido);
  //  }
}
