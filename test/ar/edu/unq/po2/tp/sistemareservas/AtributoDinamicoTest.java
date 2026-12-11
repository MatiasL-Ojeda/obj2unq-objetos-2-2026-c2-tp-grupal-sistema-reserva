package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AtributoDinamicoTest {

    private TipoAtributo tipoMock;

    private AtributoDinamico atributoObligatorio;
    private AtributoDinamico atributoOpcional;

    @BeforeEach
    void setUp() {
        tipoMock = mock(TipoAtributo.class);
        atributoObligatorio = new AtributoDinamico("CapacidadMaxima", true, tipoMock);
        atributoOpcional = new AtributoDinamico("PoliticaMascotas", false, tipoMock);
    }

    @Test
    void crearAtributoConNombreInvalidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new AtributoDinamico(null, true, tipoMock));
        assertThrows(IllegalArgumentException.class,
                () -> new AtributoDinamico("  ", true, tipoMock));
    }

    @Test
    void crearAtributoConTipoNuloLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new AtributoDinamico("CapacidadMaxima", true, null));
    }

    @Test
    void asignarValorNumericoDespachaAValidarNumeroEnTipo() {
        when(tipoMock.validarNumero(4)).thenReturn(true);

        atributoObligatorio.asignarValor(new ValorAtributoNumerico(4));

        verify(tipoMock).validarNumero(4);
        assertTrue(atributoObligatorio.esValido());
    }

    @Test
    void asignarValorTextoDespachaAValidarTextoEnTipo() {
        when(tipoMock.validarTexto("Pet friendly")).thenReturn(true);

        atributoOpcional.asignarValor(new ValorAtributoTexto("Pet friendly"));

        verify(tipoMock).validarTexto("Pet friendly");
        assertTrue(atributoOpcional.esValido());
    }

    @Test
    void asignarValorBooleanoYFechaDespachaAMetodosCorrespondientes() {
        LocalDate fecha = LocalDate.of(2026, 12, 20);
        when(tipoMock.validarBooleano(true)).thenReturn(true);
        when(tipoMock.validarFecha(fecha)).thenReturn(true);

        AtributoDinamico attrBool = new AtributoDinamico("PermiteMascotas", false, tipoMock);
        AtributoDinamico attrFecha = new AtributoDinamico("FechaLimite", true, tipoMock);

        attrBool.asignarValor(new ValorAtributoBooleano(true));
        attrFecha.asignarValor(new ValorAtributoFecha(fecha));

        verify(tipoMock).validarBooleano(true);
        verify(tipoMock).validarFecha(fecha);
        assertTrue(attrBool.esValido());
        assertTrue(attrFecha.esValido());
    }

    @Test
    void siTipoRechazaValorAlAsignarLanzaExcepcion() {
        when(tipoMock.validarNumero(any())).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> atributoObligatorio.asignarValor(new ValorAtributoNumerico(10)));

        verify(tipoMock).validarNumero(10);
        assertFalse(atributoObligatorio.esValido());
    }

    @Test
    void atributoObligatorioSinValorRetornaFalseSinConsultarTipo() {
        assertFalse(atributoObligatorio.esValido());
        verifyNoInteractions(tipoMock);
    }

    @Test
    void atributoOpcionalSinValorRetornaTrueSinConsultarTipo() {
        assertTrue(atributoOpcional.esValido());
        verifyNoInteractions(tipoMock);
    }
}

