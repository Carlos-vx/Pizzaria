package com.turmatds2.tds2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.turmatds2.tds2.model.Cliente;
import com.turmatds2.tds2.repository.ClienteRepository;

@Service
public class ClienteService {
    
    private final ClienteRepository clienteRepository;

    public ClienteService (ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    public List<Cliente> listarTodas() {
        return clienteRepository.findAll();
    }
    public Cliente salvar (Cliente cliente) {
        try {
            return clienteRepository.save(cliente);
        } catch (Exception e) {
            throw new RuntimeException ("Falha ao salvar Cliente");
        } 
    }
    public Cliente buscarPorId (Long id) {
        try {
            return clienteRepository.findById(id)
          .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Erro ao buscar cliente com ID: " + id);
        }
    }
    public void deletar (Long id) {
        try {
            clienteRepository.deleteById(id);
        } catch (RuntimeException e) {
          throw new IllegalArgumentException("Erro ao deletar cliente com ID: " + id);
        }
    }
}
