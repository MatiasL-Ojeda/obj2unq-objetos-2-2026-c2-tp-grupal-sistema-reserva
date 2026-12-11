package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mock;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservaTest {

    private Set<ObservadorEstadoReserva> subsistemas;

    private Cliente cliente;

    private ItemCatalogo item1;

    private ItemCatalogo item2;

    private EstadoReserva estadoMock;

    private EstadoReserva nuevoEstadoMock;

    private Reserva reserva;

    private ObservadorEstadoReserva subsistema1;
    private ObservadorEstadoReserva subsistema2;
    @BeforeEach
    void setUp() {
        subsistema1 = mock(Subsistema.class);
        subsistema2 = mock(Subsistema.class);
        subsistemas = new HashSet<>();
        item1 = mock(ItemCatalogo.class);
        item2 = mock(ItemCatalogo.class);
        estadoMock = mock(EstadoReserva.class);
        nuevoEstadoMock = mock(EstadoReserva.class);
        cliente = mock(Cliente.class);
        reserva = new Reserva(cliente, subsistemas);
        subsistemas.add(subsistema1);
        subsistemas.add(subsistema2);
        when(cliente.Correo()).thenReturn("mailDePrueba@mail.com");
    }

    @Test
    void constructor_debeIniciarEnSolicitudPendienteConListaVacia() {
        assertInstanceOf(EstadoSolicitudPendiente.class, reserva.getEstadoActual());
        assertTrue(reserva.getItems().isEmpty());
    }

    @Test
    void agregarServicio_cuandoEstadoEsSolicitudPendiente_debeAgregarItem() {
        reserva.agregarServicio(item1);
        reserva.agregarServicio(item2);

        List<ItemCatalogo> items = reserva.getItems();
        assertEquals(2, items.size());
        assertEquals(List.of(item1, item2), items);
    }

    @Test
    void agregarServicio_cuandoEstadoNoEsSolicitudPendiente_debeLanzarExcepcion() {
        reserva.setEstadoActual(new EstadoCancelada());

        OperacionReservaInvalidaException ex = assertThrows(
                OperacionReservaInvalidaException.class,
                () -> reserva.agregarServicio(item1)
        );

        assertEquals("No se puede realizar esa accion en este momento.", ex.getMessage());
        assertTrue(reserva.getItems().isEmpty());
    }

    @Test
    void cambiarEstadoNotificaSubsistemas() {
        EstadoReserva nuevoEstado = new EstadoConfirmada();
        String mail = "mailDePrueba@mail.com";
        reserva.setEstadoActual(nuevoEstado);

        verify(subsistema1).reservaConfirmada(mail);
    }

    @Test
    void confirmarReserva_debeDelegarEnEstadoActual() {
        reserva.setEstadoActual(estadoMock);

        reserva.confirmarReserva();

        verify(estadoMock).confirmar(reserva);
    }

    @Test
    void cancelarReserva_debeDelegarEnEstadoActual() {
        reserva.setEstadoActual(estadoMock);

        reserva.cancelarReserva();

        verify(estadoMock).cancelar(reserva);
    }

    @Test
    void checkearReserva_debeDelegarEnEstadoActual() {
        reserva.setEstadoActual(estadoMock);

        reserva.checkearReserva();

        verify(estadoMock).checkear(reserva);
    }

    @Test
    void comenzarReserva_debeDelegarEnEstadoActual() {
        reserva.setEstadoActual(estadoMock);

        reserva.comenzarReserva();

        verify(estadoMock).comenzar(reserva);
    }

    @Test
    void finalizarReserva_debeDelegarEnEstadoActual() {
        reserva.setEstadoActual(estadoMock);

        reserva.finalizarReserva();

        verify(estadoMock).finalizar(reserva);
    }
}