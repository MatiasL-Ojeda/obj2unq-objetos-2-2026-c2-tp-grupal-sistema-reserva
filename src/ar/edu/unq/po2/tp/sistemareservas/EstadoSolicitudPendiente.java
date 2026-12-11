package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoSolicitudPendiente extends EstadoReserva {
    @Override
    public void confirmar(Reserva r){
        r.setEstadoActual(new EstadoConfirmada());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
    @Override
    public void notificarSubsistema(ObservadorEstadoReserva subsistema, String mail){}
    @Override
    public void agregarServicio(Reserva reserva, ItemCatalogo item){
        reserva.agregarServicioConfirmado(item);
    }
}