package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoNumerico extends ValorAtributo {
    private int numero;

    public ValorAtributoNumerico(int numero) {
        this.numero = numero;
    }

    @Override
    public boolean esAdmitidoPor(TipoDeAtributo tda) {
        return tda.admiteNumerico(this);
    }

    @Override
    public boolean estaVacio() {
        return false;
    }
}
