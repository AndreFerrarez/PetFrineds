package com.infnet.petShop.transporte.service;

import com.infnet.petShop.integration.PedidoTransporteEvent;
import com.infnet.petShop.transporte.config.TransporteRabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class TransporteListener {

    @RabbitListener(queues = TransporteRabbitConfig.QUEUE_TRANSPORTE)
    public void criarEntrega(PedidoTransporteEvent evento) {
        System.out.println("=================================================");
        System.out.println("🚚 TRANSPORTE: Recebi ordem de envio!");
        System.out.println("Pedido ID: " + evento.getPedidoId());
        System.out.println("Cliente: " + evento.getNomeCliente());
        System.out.println("Endereço: " + evento.getRua() + ", " + evento.getCidade() + " - " + evento.getCep());
        System.out.println(">> Caminhão agendado!");
        System.out.println("=================================================");
    }
}