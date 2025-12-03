
package com.infnet.petShop.almoxarifado.domain;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
public class Quantidade {

    private int valor;

    public Quantidade(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.valor = valor;
    }

    // Métodos utilitários para regra de negócio
    public Quantidade adicionar(int qtd) {
        return new Quantidade(this.valor + qtd);
    }

    public Quantidade remover(int qtd) {
        return new Quantidade(this.valor - qtd);
    }
}