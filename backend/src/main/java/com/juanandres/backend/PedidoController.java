package com.juanandres.backend;

import java.util.List;
import org.springframework.data.domain.Sort;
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

    record NuevoPedido(int mesa, List<String> platos) {}

    record CambioEstado(int id, String estado) {}

    private final PedidoRepository repositorio;

    public PedidoController(PedidoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Pedido> listar() {
        return repositorio.findAll(Sort.by("id"));
    }

    @PostMapping
    public Pedido crear(@RequestBody NuevoPedido nuevo) {
        return repositorio.save(new Pedido(nuevo.mesa(), nuevo.platos(), "pendiente"));
    }

    @PatchMapping
    public Pedido cambiar(@RequestBody CambioEstado cambio) {
        Pedido pedido = repositorio.findById(cambio.id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el pedido"));
        pedido.setEstado(cambio.estado());
        return repositorio.save(pedido);
    }
}
