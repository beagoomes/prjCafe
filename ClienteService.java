package com.Bea.br.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Bea.br.dto.ClienteRequestDTO;
import com.Bea.br.dto.ClienteResponseDTO;
import com.Bea.br.services.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @Autowired
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Buscar cliente por nome
    @GetMapping("/buscar")
    public ClienteResponseDTO getClienteByName(@RequestParam String nome) {
        return clienteService.getClienteByName(nome);
    }

    // Salvar cliente
    @PostMapping
    public ClienteResponseDTO salvarCliente(@RequestBody ClienteRequestDTO cliente) {
        return clienteService.saveCliente(cliente);
    }

    // Listar todos os clientes
    @GetMapping
    public List<ClienteResponseDTO> listarClientes() {
        return clienteService.listarDTO();
    }

    // Deletar cliente por ID
    @DeleteMapping("/{id}")
    public void deletarCliente(@PathVariable Long id) {
        clienteService.deletar(id);
    }
}