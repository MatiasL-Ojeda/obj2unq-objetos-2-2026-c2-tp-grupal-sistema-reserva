package ar.edu.unq.po2.tp.sistemareservas;

public abstract class TipoDeAtributo {
    public boolean admite(ValorAtributo valor) {
        return valor != null && valor.esAdmitidoPor(this);
    }

    public boolean admiteTexto(ValorAtributoTexto valor) {
        return false;
    }

    public boolean admiteNumerico(ValorAtributoNumerico valor) {
        return false;
    }

    public boolean admiteBooleano(ValorAtributoBooleano valor) {
        return false;
    }

    public boolean admiteFecha(ValorAtributoFecha valor) {
        return false;
    }

    public boolean admiteTransporte(ValorAtributoTransporte valor) {
        return false;
    }
}
