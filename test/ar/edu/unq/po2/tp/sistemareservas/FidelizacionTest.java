package ar.edu.unq.po2.tp.sistemareservas;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class FidelizacionTest {

    private MailSender remitente;
    private CuponGenerator generador;
    private Fidelizacion fidelizacion;

    @BeforeEach
    void setUp() {
        remitente = mock(MailSender.class);
        generador = mock(CuponGenerator.class);
        fidelizacion = new Fidelizacion(remitente, generador);
    }

    @Test
    void generaCuponDelCincoPorCientoCuandoSeCancelaLaReserva() {
        Cupon cupon = mock(Cupon.class);

        when(generador.generarCupon(5)).thenReturn(cupon);

        fidelizacion.reservaCancelada("cliente@gmail.com");

        verify(generador).generarCupon(5);

        verify(remitente).enviarMail(eq("cliente@gmail.com"),
                                     eq("Cancelación"),
                                     anyString(),
                                     same(cupon));
    }

}