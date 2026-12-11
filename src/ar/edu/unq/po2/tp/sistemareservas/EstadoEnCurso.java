package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoEnCurso extends EstadoReserva {
    @Override
    public void finalizar(Reserva r){
        r.setEstadoActual(new EstadoFinalizada());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
    @Override
    public void notificarSubsistema(ObservadorEstadoReserva subsistema, String mail){
        subsistema.reservaEnCurso(mail);
    }
}
