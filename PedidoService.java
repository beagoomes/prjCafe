package com.Bea.br.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.Bea.br.dto.PedidoRequestDTO;
import com.Bea.br.dto.PedidoResponseDTO;
import com.Bea.br.services.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    @Autowired
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Salvar pedido
    @PostMapping
    public PedidoResponseDTO salvarPedido(@RequestBody PedidoRequestDTO pedido) {
        return pedidoService.save(pedido);
    }

    // Listar todos os pedidos
    @GetMapping
    public List<PedidoResponseDTO> listarPedidos() {
        return pedidoService.listarDTO();
    }
    
    // Atualizar pedido
    @PutMapping("/{id}")
    public PedidoResponseDTO atualizarPedido(@PathVariable Long id,@RequestBody PedidoRequestDTO pedido) {
        return pedidoService.update(id, pedido);
    }

    // Deletar pedido
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarPedido(@PathVariable Long id) {
        pedidoService.deletar(id);
    }
}