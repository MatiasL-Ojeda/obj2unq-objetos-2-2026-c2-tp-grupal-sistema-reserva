package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mock;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservaTest {

    private SistemasPerifericos subsistemas;

    private ItemCatalogo item1;

    private ItemCatalogo item2;

    private EstadoReserva estadoMock;

    private EstadoReserva nuevoEstadoMock;

    private Reserva reserva;

    @BeforeEach
    void setUp() {
        item1 = mock(ItemCatalogo.class);
        item2 = mock(ItemCatalogo.class);
        estadoMock = mock(EstadoReserva.class);
        nuevoEstadoMock = mock(EstadoReserva.class);
        subsistemas = mock(SistemasPerifericos.class);
        reserva = new Reserva(subsistemas);
    }

    @Test
    void constructor_debeIniciarEnSolicitudPendienteConListaVacia() {
        assertInstanceOf(EstadoSolicitudPendiente.class, reserva.getEstadoActual());
        assertEquals(TipoEstadoReserva.SOLICITUD_PENDIENTE, reserva.getEstadoActual().getTipo());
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
        when(estadoMock.getTipo()).thenReturn(TipoEstadoReserva.CONFIRMADA);
        reserva.setEstadoActual(estadoMock);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> reserva.agregarServicio(item1)
        );

        assertEquals("No se puede agregar servicios en este momento.", ex.getMessage());
        assertTrue(reserva.getItems().isEmpty());
    }

    @Test
    void setEstadoActual_debeNotificarSubsistemasYActualizarEstado() {
        EstadoReserva estadoInicial = reserva.getEstadoActual();

        reserva.setEstadoActual(nuevoEstadoMock);

        InOrder inOrder = inOrder(subsistemas);
        inOrder.verify(subsistemas).notificar(estadoInicial, nuevoEstadoMock);
        inOrder.verifyNoMoreInteractions();
        assertSame(nuevoEstadoMock, reserva.getEstadoActual());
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
