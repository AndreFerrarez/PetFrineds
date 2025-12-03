package com.infnet.petShop.almoxarifado.service;

import com.infnet.petShop.almoxarifado.config.AlmoxarifadoRabbitConfig;
import com.infnet.petShop.integration.PedidoSeparacaoEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class AlmoxarifadoListener {

    @RabbitListener(queues = AlmoxarifadoRabbitConfig.QUEUE_ALMOXARIFADO)
    public void separarProduto(PedidoSeparacaoEvent evento) {
        System.out.println("📦 ALMOXARIFADO: Recebi solicitação de separação!");
        System.out.println("ID do Pedido: " + evento.getPedidoId());
        System.out.println("Produto ID: " + evento.getProductId());
        System.out.println("Quantidade: " + evento.getQuantidade());
    }
}