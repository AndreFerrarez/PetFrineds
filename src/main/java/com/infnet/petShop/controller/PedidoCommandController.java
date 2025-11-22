package com.infnet.petShop.controller;

import com.infnet.petShop.services.PedidoCommandService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/pedidos")
public class PedidoCommandController {

    private final PedidoCommandService pedidoCommandService;

    public PedidoCommandController(PedidoCommandService pedidoCommandService) {
        this.pedidoCommandService = pedidoCommandService;
    }

    @PostMapping
    public CompletableFuture<String> createPedido(@RequestBody PedidoDTO pedidoDTO) {
        return pedidoCommandService.createPedido(pedidoDTO.customerId, pedidoDTO.productId);
    }

    // Classe auxiliar simples para receber o JSON
    static class PedidoDTO {
        public Long customerId;
        public int productId;
    }
}