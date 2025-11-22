package com.infnet.petShop.services;

import com.infnet.petShop.commands.CreatePedidoCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class PedidoCommandService {

    private final CommandGateway commandGateway;

    public PedidoCommandService(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    public CompletableFuture<String> createPedido(Long customerId, int productId) {
        String id = UUID.randomUUID().toString();
        // Status inicial definido como "CREATED"
        CreatePedidoCommand command = new CreatePedidoCommand(id, customerId, productId, "CREATED");
        return commandGateway.send(command);
    }
}
