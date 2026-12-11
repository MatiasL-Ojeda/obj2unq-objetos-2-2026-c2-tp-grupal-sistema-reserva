package ar.edu.unq.po2.tp.sistemareservas;

public class GeneradorFactura extends Subsistema {
    private final VoucherGenerator generator;

    public GeneradorFactura(MailSender remitente, VoucherGenerator generador) {
        super(remitente);
        this.generator = generador;
    }

    @Override
    public void reservaFinalizada(String direccionDestino){
        Comprobante comprobante = generator.generarComprobante();
        remitente.enviarMail(direccionDestino,
                "Finalización de reserva",
                "Gracias por reservar con nosotros, lo esperamos nuevamente.",
                comprobante);
    }
}