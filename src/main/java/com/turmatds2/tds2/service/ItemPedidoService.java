package com.turmatds2.tds2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.turmatds2.tds2.model.ItemPedido;
import com.turmatds2.tds2.repository.ItemPedidoRepository;

@Service
public class ItemPedidoService {
    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoService (ItemPedidoRepository itemPedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
    }
    public List<ItemPedido> listarTodas () {
        return itemPedidoRepository.findAll();
    }
    public ItemPedido salvar (ItemPedido itemPedido) {
        return itemPedidoRepository.save(itemPedido);
    }
    public ItemPedido buscarItemPedido (Long codIntemPedido) {
        return itemPedidoRepository.findById(codIntemPedido)
         .orElseThrow(() -> new RuntimeException("Entregador não encontrado"));
    }
    public void deletar (Long codItemPedido) {
        itemPedidoRepository.deleteById(codItemPedido);
    }
}
