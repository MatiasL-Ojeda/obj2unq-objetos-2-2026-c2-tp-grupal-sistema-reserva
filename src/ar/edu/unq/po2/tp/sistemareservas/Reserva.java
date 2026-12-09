package ar.edu.unq.po2.tp.sistemareservas;

import java.util.LinkedList;
import java.util.List;

public class Reserva {
    private final List<ItemCatalogo> items = new LinkedList<>();// El catálogo de los servicios elegidos por el cliente.
    private EstadoReserva estadoActual; // El estado de la reserva del cliente.
    private final SistemasPerifericos subsistemas;

    public Reserva(SistemasPerifericos subsistemas){
        this.estadoActual = new EstadoSolicitudPendiente();
        this.subsistemas = subsistemas;
    }
    public void agregarServicio(ItemCatalogo servicioAAgregar){
        if (estadoActual.getTipo() == TipoEstadoReserva.SOLICITUD_PENDIENTE){
            items.add(servicioAAgregar);
        }
        else {
            throw new IllegalStateException("No se puede agregar servicios en este momento.");
        }
    }
    public void setEstadoActual(EstadoReserva er){
        subsistemas.notificar(estadoActual, er);
        this.estadoActual = er;
    }
    public List<ItemCatalogo> getItems(){return items;}
    public EstadoReserva getEstadoActual() {
        return estadoActual;
    }
    public void confirmarReserva(){estadoActual.confirmar(this);}
    public void cancelarReserva(){estadoActual.cancelar(this);}
    public void checkearReserva(){estadoActual.checkear(this);}
    public void comenzarReserva(){estadoActual.comenzar(this);}
    public void finalizarReserva(){estadoActual.finalizar(this);}
}
