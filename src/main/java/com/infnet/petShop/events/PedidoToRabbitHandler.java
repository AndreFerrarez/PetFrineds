package com.infnet.petShop.events;

import com.infnet.petShop.almoxarifado.config.AlmoxarifadoRabbitConfig;
import com.infnet.petShop.integration.PedidoSeparacaoEvent;
import com.infnet.petShop.integration.PedidoTransporteEvent;
import com.infnet.petShop.transporte.config.TransporteRabbitConfig;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class PedidoToRabbitHandler {

    private final RabbitTemplate rabbitTemplate;

    public PedidoToRabbitHandler(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @EventHandler
    public void on(PedidoCreatedEvent event) {
        System.out.println("🔄 INTEGRATION: Convertendo Evento de Domínio para Mensageria...");

        // 1. Envia para o Almoxarifado
        PedidoSeparacaoEvent eventoEstoque = new PedidoSeparacaoEvent(
                event.getId(),
                event.getProductId(),
                1 // Quantidade fixa 1 para este exemplo
        );
        rabbitTemplate.convertAndSend(AlmoxarifadoRabbitConfig.QUEUE_ALMOXARIFADO, eventoEstoque);

        // 2. Envia para o Transporte
        PedidoTransporteEvent eventoTransporte = new PedidoTransporteEvent(
                event.getId(),
                "Cliente Exemplo", // Simulado pois não tenho Cliente no evento original
                "Rua das Flores, 123",
                "20000-000",
                "Rio de Janeiro"
        );
        rabbitTemplate.convertAndSend(TransporteRabbitConfig.QUEUE_TRANSPORTE, eventoTransporte);
    }
}