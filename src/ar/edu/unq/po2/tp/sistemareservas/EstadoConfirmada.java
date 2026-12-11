package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoConfirmada extends EstadoReserva{
    @Override
    public void checkear(Reserva r) {
        r.setEstadoActual(new EstadoEnCheckin());
    }

    @Override
    public void cancelar(Reserva r){

        r.setEstadoActual(new EstadoCancelada());
    }
    @Override
    public void notificarSubsistema(ObservadorEstadoReserva subsistema, String mail){
        subsistema.reservaConfirmada(mail);
    }
}
