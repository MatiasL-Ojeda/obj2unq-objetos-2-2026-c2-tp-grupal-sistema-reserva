package ar.edu.unq.po2.tp.sistemareservas;

import java.util.LinkedList;
import java.util.List;

public class Catalogo {
    private final List<ItemCatalogo> catalogo = new LinkedList<>() {
    }; // El catálogo de los servicios elegidos por el cliente.
    private Reserva estadoReserva = new SolicitudPendiente(); // El estado de la reserva inicial del cliente.
    private final SistemasPerifericos subsistemas;

    public Catalogo(ItemCatalogo itemCatalogo, SistemasPerifericos subsistemas){
        this.subsistemas = subsistemas;
    }
    public void agregarServicicio(ItemCatalogo servicioAAgregar){
        if (estadoReserva.getEstadoActual() == TipoEstadoReserva.SOLICITUD_PENDIENTE){
            catalogo.add(servicioAAgregar);
        }
        else {
            throw new IllegalStateException("No se puede agregar servicios en este momento.");
        }
    }
    public void confirmarReserva(){
        estadoReserva.confirmar(this.estadoReserva, this);
    }
    public void setReserva(Reserva r){
        subsistemas.notificar(estadoReserva, r);
        this.estadoReserva = r;
    }
    public Reserva getEstadoReserva() {
        return estadoReserva;
    }
}
