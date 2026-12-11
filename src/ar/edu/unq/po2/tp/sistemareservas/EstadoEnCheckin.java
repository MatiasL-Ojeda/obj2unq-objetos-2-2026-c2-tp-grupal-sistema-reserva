package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoEnCheckin extends EstadoReserva {
    @Override
    public void comenzar(Reserva r){
        r.setEstadoActual(new EstadoEnCurso());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
    @Override
    public void notificarSubsistema(ObservadorEstadoReserva subsistema, String mail){
        subsistema.reservaEnCheckin(mail);
    }
}
