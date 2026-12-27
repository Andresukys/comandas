package com.juanandres.backend;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    record Pedido(int id, int mesa, List<String> platos, String estado) {}

    record NuevoPedido(int mesa, List<String> platos) {}

    record CambioEstado(int id, String estado) {}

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

    @PatchMapping
    public Pedido cambiar(@RequestBody CambioEstado cambio) {
        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);
            if (p.id() == cambio.id()) {
                Pedido nuevo = new Pedido(p.id(), p.mesa(), p.platos(), cambio.estado());
                pedidos.set(i, nuevo);
                return nuevo;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el pedido");
    }
}
