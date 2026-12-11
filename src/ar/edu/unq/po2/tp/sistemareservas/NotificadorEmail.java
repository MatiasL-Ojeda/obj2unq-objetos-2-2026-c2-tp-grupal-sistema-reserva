package ar.edu.unq.po2.tp.sistemareservas;

public class NotificadorEmail extends Subsistema {
    private final Object adjunto;

    public NotificadorEmail(MailSender remitente, Object adjunto) {
        super(remitente);
        this.adjunto = adjunto;
    }
    @Override
    public void reservaConfirmada(String direccionDestino){
        remitente.enviarMail(
                direccionDestino,
                "Su reserva fue confirmada",
                "Usted ha confirmado su reserva, lo estaremos esperando.",
                adjunto);
    }
    @Override
    public void reservaEnCurso(String direccionDestino){
        remitente.enviarMail(
                direccionDestino,
                "Reserva en curso",
                "Esperamos que este disfrutando de su reserva.",
                adjunto);
    }
    @Override
    public void reservaFinalizada(String direccionDestino){
        remitente.enviarMail(
                direccionDestino,
                "Finalización de reserva",
                "Gracias por reservar con nosotros, lo esperamos nuevamente.",
                adjunto);
    }
}
