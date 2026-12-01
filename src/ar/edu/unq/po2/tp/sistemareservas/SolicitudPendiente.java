package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.SOLICITUD_PENDIENTE;

public class SolicitudPendiente extends Reserva{
    private final TipoEstadoReserva estadoActual = SOLICITUD_PENDIENTE;
    @Override
    public void confirmar(Reserva r, Catalogo c){
        c.setReserva(new Confirmada());
    }
    @Override
    public void cancelar(Reserva r, Catalogo c){
        c.setReserva(new Cancelada());
    }
    @Override
    public void agregarServicio(ItemCatalogo itemCatalogoCliente, ItemCatalogo servicioAAgregar){
        itemCatalogoCliente.addCatalogo(servicioAAgregar);
    }
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
}