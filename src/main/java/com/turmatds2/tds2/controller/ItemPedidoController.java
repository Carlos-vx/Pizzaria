package com.turmatds2.tds2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turmatds2.tds2.model.ItemPedido;
import com.turmatds2.tds2.service.ItemPedidoService;

@RestController
@RequestMapping("/ItemPedido")
public class ItemPedidoController {
    private final ItemPedidoService itemPedidoService;

    public ItemPedidoController (ItemPedidoService itemPedidoService) {
        this.itemPedidoService = itemPedidoService;
    }
    @GetMapping
    public List<ItemPedido> listar () {
        return itemPedidoService.listarTodas();
    }
    @PostMapping
    public ItemPedido criar (@RequestBody ItemPedido itempPedido) {
        return itemPedidoService.salvar(itempPedido);
    }
    @GetMapping("/{codIntemPedido}")
    public ItemPedido buscarId (@PathVariable Long codIntemPedido) {
        return itemPedidoService.buscarItemPedido(codIntemPedido);
    }
    @DeleteMapping("/{codIntemPedido}") 
    public void deletar (@PathVariable Long codIntemPedido) {
        itemPedidoService.deletar(codIntemPedido);
    }
}
