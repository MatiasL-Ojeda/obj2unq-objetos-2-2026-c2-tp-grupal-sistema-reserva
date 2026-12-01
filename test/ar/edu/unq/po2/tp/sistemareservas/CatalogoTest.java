package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatalogoTest {

    private SistemasPerifericos perifericos;
    private ItemCatalogo itemCatalogo;
    private Catalogo sistema;

    @BeforeEach
    void setUp() {
        perifericos = mock(SistemasPerifericos.class);
        itemCatalogo = mock(ItemCatalogo.class);
        sistema     = new Catalogo(itemCatalogo, perifericos);
    }

    @Test
    void notificaCuandoCambiaElEstado() {
        Reserva nuevoEstado = new Confirmada();

        sistema.setReserva(nuevoEstado);

        verify(perifericos).notificar(any(SolicitudPendiente.class), same(nuevoEstado));
    }

    @Test
    void actualizaElEstadoDeLaReserva() {
        Reserva nuevoEstado = new Confirmada();

        sistema.setReserva(nuevoEstado);

        assertSame(nuevoEstado, sistema.getEstadoReserva());
    }

    @Test
    void confirmaReservaActualizandoEstadoAConfirmada() {
        sistema.confirmarReserva();

        assertTrue(sistema.getEstadoReserva() instanceof Confirmada);
        verify(perifericos).notificar(any(SolicitudPendiente.class), any(Confirmada.class));
    }

    @Test
    void agregaServicioCuandoEstadoEsSolicitudPendiente() {
        ItemCatalogo nuevoServicio = mock(ItemCatalogo.class);

        sistema.agregarServicicio(nuevoServicio);

        verify(itemCatalogo).addCatalogo(nuevoServicio);
    }

    @Test
    void lanzarExcepcionAlAgregarServicioEnEstadoConfirmada() {
        sistema.confirmarReserva();
        ItemCatalogo nuevoServicio = mock(ItemCatalogo.class);

        assertThrows(IllegalStateException.class, () -> sistema.agregarServicicio(nuevoServicio));
    }
}
