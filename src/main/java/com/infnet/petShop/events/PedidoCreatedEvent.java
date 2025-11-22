package com.infnet.petShop.events;

import com.infnet.petShop.core.BaseEvent;
import lombok.Getter;

@Getter
public class PedidoCreatedEvent extends BaseEvent<String> {

    private final Long customerId;
    private final int productId;
    private final String status;

    public PedidoCreatedEvent(String id, Long customerId, int productId, String status) {
        super(id);
        this.customerId = customerId;
        this.productId = productId;
        this.status = status;
    }
}