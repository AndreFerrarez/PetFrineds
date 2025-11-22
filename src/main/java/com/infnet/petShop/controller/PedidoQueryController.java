package com.infnet.petShop.controller;

import com.infnet.petShop.model.Pedido;
import com.infnet.petShop.query.FindAllPedidosQuery;
import com.infnet.petShop.query.FindPedidoByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/pedidos")
public class PedidoQueryController {

    private final QueryGateway queryGateway;

    public PedidoQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    // Executa a query da questão 8 (Buscar todos)
    @GetMapping
    public CompletableFuture<List<Pedido>> getAll() {
        return queryGateway.query(
                new FindAllPedidosQuery(),
                ResponseTypes.multipleInstancesOf(Pedido.class)
        );
    }

    // Executa a query da questão 10 (Buscar por ID)
    @GetMapping("/{id}")
    public CompletableFuture<Pedido> getById(@PathVariable String id) {
        return queryGateway.query(
                new FindPedidoByIdQuery(id),
                ResponseTypes.instanceOf(Pedido.class)
        );
    }
}