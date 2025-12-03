package com.infnet.petShop.integration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoTransporteEvent {
    private String pedidoId;
    private String nomeCliente;
    private String rua;
    private String cep;
    private String cidade;
}