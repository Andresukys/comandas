package com.juanandres.backend;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    record Pedido(int id, int mesa, List<String> platos, String estado) {}

    record NuevoPedido(int mesa, List<String> platos) {}

    // En memoria: despues ira en PostgreSQL
    private final List<Pedido> pedidos = new ArrayList<>();

    @GetMapping
    public List<Pedido> listar() {
        return pedidos;
    }

    @PostMapping
    public Pedido crear(@RequestBody NuevoPedido nuevo) {
        Pedido pedido = new Pedido(pedidos.size() + 1, nuevo.mesa(), nuevo.platos(), "pendiente");
        pedidos.add(pedido);
        return pedido;
    }
}
