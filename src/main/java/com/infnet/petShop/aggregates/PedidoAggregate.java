package com.infnet.petShop.aggregates;

import com.infnet.petShop.commands.CreatePedidoCommand;
import com.infnet.petShop.events.PedidoCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class PedidoAggregate {

    @AggregateIdentifier
    private String id;
    private Long customerId;
    private int productId;
    private String status;

    // Construtor padrão exigido pelo Axon
    public PedidoAggregate() {
    }

    // Tarefa 6: Command Handler (Decisão)
    @CommandHandler
    public PedidoAggregate(CreatePedidoCommand command) {
        // Aqui poderíamos ter validações de regra de negócio
        AggregateLifecycle.apply(new PedidoCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getProductId(),
                command.getStatus()
        ));
    }

    // Tarefa 7: Event Sourcing Handler (Mudança de Estado)
    @EventSourcingHandler
    public void on(PedidoCreatedEvent event) {
        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.productId = event.getProductId();
        this.status = event.getStatus();
    }
}