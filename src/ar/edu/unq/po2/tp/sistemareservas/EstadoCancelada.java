package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoCancelada extends EstadoReserva {
    @Override
    public void notificarSubsistema(Subsistema subsistema, String mail){
        subsistema.reservaCancelada(mail);
    }
}
