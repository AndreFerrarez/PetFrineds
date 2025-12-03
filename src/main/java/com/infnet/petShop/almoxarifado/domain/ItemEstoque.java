package com.infnet.petShop.almoxarifado.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ItemEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int productId; // ID de referência ao produto

    @Embedded
    private Quantidade quantidadeDisponivel;

    // Construtor auxiliar
    public ItemEstoque(int productId, int quantidadeInicial) {
        this.productId = productId;
        this.quantidadeDisponivel = new Quantidade(quantidadeInicial);
    }

    public void baixarEstoque(int qtd) {
        this.quantidadeDisponivel = this.quantidadeDisponivel.remover(qtd);
    }
}