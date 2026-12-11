package ar.edu.unq.po2.tp.sistemareservas;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Reserva {
    private final Cliente cliente;
    private final Set<ObservadorEstadoReserva> subsistemas;
    private final List<ItemCatalogo> items = new LinkedList<>();// El catálogo de los servicios elegidos por el cliente.
    private EstadoReserva estadoActual; // El estado de la reserva del cliente.

    public Reserva(Cliente cliente, Set<ObservadorEstadoReserva> subsistemas){
        this.cliente = cliente;
        this.estadoActual = new EstadoSolicitudPendiente();
        this.subsistemas = subsistemas;
    }
    public void agregarServicio(ItemCatalogo item){
        estadoActual.agregarServicio(this, item);
    }
    public void agregarServicioConfirmado(ItemCatalogo servicioAAgregar){
        items.add(servicioAAgregar);
    }
    public void setEstadoActual(EstadoReserva er){
        this.notificar(er);
        this.estadoActual = er;
    }
    public void notificar (EstadoReserva cambio) {
        this.subsistemas.forEach( subsistema -> cambio.notificarSubsistema(subsistema, cliente.Correo()));
    } // Se le notifica a cada subsistema que hubo un cambio.
    public EstadoReserva getEstadoActual(){return estadoActual;}
    public List<ItemCatalogo> getItems(){return items;}
    public void confirmarReserva(){estadoActual.confirmar(this);}
    public void cancelarReserva(){estadoActual.cancelar(this);}
    public void checkearReserva(){estadoActual.checkear(this);}
    public void comenzarReserva(){estadoActual.comenzar(this);}
    public void finalizarReserva(){estadoActual.finalizar(this);}
    public void agregarSubsistema (Subsistema sub) { this.subsistemas.add(sub); } // agrega un subsistema.
    public void eliminarSubsistema (Subsistema sub) { this.subsistemas.remove(sub); } // elimina un subsistema.
}