package com.juanandres.backend;

import java.util.List;
import java.util.Set;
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

    private static final int NUMERO_DE_MESAS = 5;
    private static final Set<String> ESTADOS = Set.of("pendiente", "preparando", "listo");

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
        if (nuevo.mesa() < 1 || nuevo.mesa() > NUMERO_DE_MESAS) {
            throw peticionIncorrecta("La mesa no existe");
        }
        if (nuevo.platos() == null || nuevo.platos().isEmpty()
                || nuevo.platos().stream().anyMatch(plato -> plato == null || plato.isBlank())) {
            throw peticionIncorrecta("El pedido debe tener platos");
        }
        return repositorio.save(new Pedido(nuevo.mesa(), nuevo.platos(), "pendiente"));
    }

    @PatchMapping
    public Pedido cambiar(@RequestBody CambioEstado cambio) {
        if (cambio.estado() == null || !ESTADOS.contains(cambio.estado())) {
            throw peticionIncorrecta("Estado no valido");
        }
        Pedido pedido = repositorio.findById(cambio.id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el pedido"));
        pedido.setEstado(cambio.estado());
        return repositorio.save(pedido);
    }

    // 400 Bad Request: el cliente ha enviado datos que no son validos
    private ResponseStatusException peticionIncorrecta(String motivo) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, motivo);
    }
}
