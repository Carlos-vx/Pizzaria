package com.turmatds2.tds2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.turmatds2.tds2.model.Pedido;
import com.turmatds2.tds2.repository.PedidoRepository;

@Service
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    

    public PedidoService (PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }
    public List<Pedido> listarTodas () {
        return pedidoRepository.findAll();
    }
    public Pedido salvar (Pedido pedido) {
        return pedidoRepository.save(pedido);
    }
    public Pedido buscarPorPedido (Long idPedido) {
        return pedidoRepository.findById(idPedido)
        .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }
    public void deletar (Long idPedido) {
        pedidoRepository.deleteById(idPedido);
    }
}
