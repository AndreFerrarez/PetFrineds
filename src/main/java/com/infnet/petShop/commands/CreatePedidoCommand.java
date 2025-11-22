package com.infnet.petShop.commands;

import com.infnet.petShop.core.BaseCommand;
import lombok.Getter;

@Getter
public class CreatePedidoCommand extends BaseCommand<String> {

    private final Long customerId;
    private final int productId;
    private final String status;

    public CreatePedidoCommand(String id, Long customerId, int productId, String status) {
        super(id);
        this.customerId = customerId;
        this.productId = productId;
        this.status = status;
    }
}