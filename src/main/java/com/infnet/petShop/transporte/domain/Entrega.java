package com.infnet.petShop.transporte.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Entrega {

    @Id
    private String pedidoId; // Vinculo direto com o ID do Pedido (UUID)

    private String status;

    @Embedded
    private Endereco enderecoEntrega;

    public Entrega(String pedidoId, Endereco endereco) {
        this.pedidoId = pedidoId;
        this.enderecoEntrega = endereco;
        this.status = "PENDENTE";
    }

    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }
}
