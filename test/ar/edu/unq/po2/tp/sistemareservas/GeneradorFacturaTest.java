package ar.edu.unq.po2.tp.sistemareservas;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class GeneradorFacturaTest {

    private MailSender remitente;
    private VoucherGenerator generador;
    private GeneradorFactura generadorFactura;
    private Comprobante comprobante;
    private String direccionDestino = "cliente@gmail.com";
    @BeforeEach
    void setUp() {
        remitente = mock(MailSender.class);
        generador = mock(VoucherGenerator.class);
        comprobante = mock(Comprobante.class);
        generadorFactura = new GeneradorFactura(remitente, generador);
    }

    @Test
    void generaComprobanteCuandoLaReservaFinaliza() {
        // Generamos el comportamiento.
        when(generador.generarComprobante()).thenReturn(comprobante);

        generadorFactura.reservaFinalizada(direccionDestino);

        // Verificacion
        verify(generador).generarComprobante();

        verify(remitente).enviarMail(
                direccionDestino,
                "Finalización de reserva",
                "Gracias por reservar con nosotros, lo esperamos nuevamente.",
                comprobante
        );
    }

}