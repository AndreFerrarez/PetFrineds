package com.infnet.petShop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Pedido {

    @Id
    private String id; // UUID gerado pelo Axon
    private Long customerId;
    private int productId;
    private String status; // Ex: CRIADO, FINALIZADO
}