package com.infnet.petShop.integration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoSeparacaoEvent {
    private String pedidoId;
    private int productId;
    private int quantidade;
}