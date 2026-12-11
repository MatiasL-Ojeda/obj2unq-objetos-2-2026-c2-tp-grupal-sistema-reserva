package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class AtributosTest {

    @Test
    void atributoDinamico() {
        TipoBooleano tipoBooleano = new TipoBooleano();
        AtributoDinamico ad = new AtributoDinamico("Desayuno incluido", true, tipoBooleano);

        assertEquals("Desayuno incluido", ad.getNombreAtributo());
        assertTrue(ad.getObligatoriedad());
        assertTrue(ad.admite(new ValorAtributoBooleano(true)));
        assertFalse(ad.admite(new ValorAtributoTexto("si")));

        ad.setObligatoriedad(false);
        assertFalse(ad.getObligatoriedad());
    }

    @Test
    void valoresAtributosValidez() {
        ValorAtributoBooleano vab = new ValorAtributoBooleano(true);
        assertTrue(vab.esAdmitidoPor(new TipoBooleano()));
        assertFalse(vab.esAdmitidoPor(new TipoTexto()));

        ValorAtributoFecha vaf = new ValorAtributoFecha(LocalDate.now());
        assertTrue(vaf.esAdmitidoPor(new TipoFecha()));
        assertFalse(vaf.esAdmitidoPor(new TipoNumerico()));

        ValorAtributoNumerico van = new ValorAtributoNumerico(10);
        assertTrue(van.esAdmitidoPor(new TipoNumerico()));
        assertFalse(van.esAdmitidoPor(new TipoBooleano()));

        ValorAtributoTexto vat = new ValorAtributoTexto("Texto");
        assertTrue(vat.esAdmitidoPor(new TipoTexto()));
        assertFalse(vat.esAdmitidoPor(new TipoFecha()));

        ValorAtributoTransporte vatr = new ValorAtributoTransporte(mock(MetodoTraslado.class));
        assertTrue(vatr.esAdmitidoPor(new TipoTransporte()));
        assertFalse(vatr.esAdmitidoPor(new TipoTexto()));
    }

    @Test
    void atributoDefinidoObligatorioYValorNulo() {
        AtributoDinamico ad = new AtributoDinamico("Nombre", true, new TipoTexto());
        AtributoDefinido adef = new AtributoDefinido(ad, null);

        assertFalse(adef.esValido());
    }

    @Test
    void atributoDefinidoObligatorioYValorVacio() {
        AtributoDinamico ad = new AtributoDinamico("Nombre", true, new TipoTexto());
        AtributoDefinido adef = new AtributoDefinido(ad, new ValorAtributoTexto(""));

        assertFalse(adef.esValido());
    }

    @Test
    void atributoDefinidoObligatorioValido() {
        AtributoDinamico ad = new AtributoDinamico("Edad", true, new TipoNumerico());
        AtributoDefinido adef = new AtributoDefinido(ad, new ValorAtributoNumerico(25));

        assertTrue(adef.esValido());
    }

    @Test
    void atributoDefinidoObligatorioTipoInconsistente() {
        AtributoDinamico ad = new AtributoDinamico("Edad", true, new TipoNumerico());
        AtributoDefinido adef = new AtributoDefinido(ad, new ValorAtributoTexto("veinticinco"));

        assertFalse(adef.esValido());
    }

    @Test
    void atributoDefinidoNoObligatorioYValorNulo() {
        AtributoDinamico ad = new AtributoDinamico("Opcional", false, new TipoBooleano());
        AtributoDefinido adef = new AtributoDefinido(ad, null);

        assertTrue(adef.esValido());
    }

    @Test
    void atributoDefinidoNoObligatorioConValorValido() {
        AtributoDinamico ad = new AtributoDinamico("Opcional", false, new TipoBooleano());
        AtributoDefinido adef = new AtributoDefinido(ad, new ValorAtributoBooleano(false));

        assertTrue(adef.esValido());
    }
}
