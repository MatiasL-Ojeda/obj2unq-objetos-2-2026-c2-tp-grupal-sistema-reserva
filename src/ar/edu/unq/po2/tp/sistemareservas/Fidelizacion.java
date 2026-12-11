package ar.edu.unq.po2.tp.sistemareservas;

public class Fidelizacion extends Subsistema {
    private final CuponGenerator generador;
    private final int descuento;

    public Fidelizacion(MailSender remitente, CuponGenerator generador) {
        super(remitente);
        this.generador = generador;
        this.descuento = 5;
    }

    @Override
    public void reservaCancelada(String direccionDestino){
        remitente.enviarMail(direccionDestino,
                "Cancelación",
                "Su reserva fue cancelada, le pfrecemos un cupon de descuento del 5% en su proxima reserva.",
                generador.generarCupon(descuento));
    }

}
