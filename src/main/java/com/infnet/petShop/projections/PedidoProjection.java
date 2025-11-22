package com.infnet.petShop.projections;

import com.infnet.petShop.events.PedidoCreatedEvent;
import com.infnet.petShop.model.Pedido;
import com.infnet.petShop.repository.PedidoRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class PedidoProjection {

    private final PedidoRepository repository;

    public PedidoProjection(PedidoRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(PedidoCreatedEvent event) {
        Pedido pedido = new Pedido(
                event.getId(),
                event.getCustomerId(),
                event.getProductId(),
                event.getStatus()
        );
        repository.save(pedido);
    }
}