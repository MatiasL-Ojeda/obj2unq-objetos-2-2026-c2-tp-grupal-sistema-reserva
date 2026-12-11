package ar.edu.unq.po2.tp.sistemareservas;

public class EstadoFinalizada extends EstadoReserva{
    @Override
    public void notificarSubsistema(Subsistema subsistema, String mail){
        subsistema.reservaFinalizada(mail);
    }
}
