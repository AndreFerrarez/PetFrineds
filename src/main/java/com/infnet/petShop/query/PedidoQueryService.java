package com.infnet.petShop.query;

import com.infnet.petShop.model.Pedido;
import com.infnet.petShop.repository.PedidoRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoQueryService {

    private final PedidoRepository repository;

    public PedidoQueryService(PedidoRepository repository) {
        this.repository = repository;
    }

    // Tarefa 8: Handler para buscar todos
    @QueryHandler
    public List<Pedido> handle(FindAllPedidosQuery query) {
        return repository.findAll();
    }

    // Tarefa 10: Handler para buscar por ID
    @QueryHandler
    public Pedido handle(FindPedidoByIdQuery query) {
        // Retorna o pedido ou null se não encontrar
        return repository.findById(query.getId()).orElse(null);
    }
}