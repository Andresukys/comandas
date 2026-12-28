package com.juanandres.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

// Pruebas unitarias: el repositorio es simulado, asi que no hace falta PostgreSQL
class PedidoControllerTest {

    private final PedidoRepository repositorio = mock(PedidoRepository.class);
    private final PedidoController controlador = new PedidoController(repositorio);

    @Test
    void guardaUnPedidoValidoComoPendiente() {
        when(repositorio.save(any(Pedido.class))).thenAnswer(llamada -> llamada.getArgument(0));

        Pedido pedido = controlador.crear(new PedidoController.NuevoPedido(2, List.of("Agua")));

        assertEquals("pendiente", pedido.getEstado());
        verify(repositorio).save(pedido);
    }

    @Test
    void rechazaUnaMesaQueNoExiste() {
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> controlador.crear(new PedidoController.NuevoPedido(-5, List.of("Agua"))));

        assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
        verifyNoInteractions(repositorio);
    }

    @Test
    void rechazaUnPedidoSinPlatos() {
        assertThrows(ResponseStatusException.class,
                () -> controlador.crear(new PedidoController.NuevoPedido(2, List.of())));

        verifyNoInteractions(repositorio);
    }

    @Test
    void rechazaUnEstadoInventado() {
        assertThrows(ResponseStatusException.class,
                () -> controlador.cambiar(new PedidoController.CambioEstado(1, "volando")));

        verifyNoInteractions(repositorio);
    }

    @Test
    void respondeNoEncontradoSiElPedidoNoExiste() {
        when(repositorio.findById(99)).thenReturn(Optional.empty());

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> controlador.cambiar(new PedidoController.CambioEstado(99, "listo")));

        assertEquals(HttpStatus.NOT_FOUND, error.getStatusCode());
    }
}
