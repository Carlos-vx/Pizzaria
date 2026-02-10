package com.turmatds2.tds2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turmatds2.tds2.model.Cliente;
import com.turmatds2.tds2.service.ClienteService;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    
    private final ClienteService clienteService;

    public ClienteController (ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @GetMapping
    public List<Cliente> listar () {
        return clienteService.listarTodas();
    }
    @PostMapping
    public Cliente criar (@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }
    @PostMapping("/{idCliente}")
    public Cliente buscarId (@PathVariable Long idCliente) {
        return clienteService.buscarPorId(idCliente);
    }
    @DeleteMapping("/{idCliente}")
    public void deletar (@PathVariable long idCliente) {
        clienteService.deletar(idCliente);
    }
}
