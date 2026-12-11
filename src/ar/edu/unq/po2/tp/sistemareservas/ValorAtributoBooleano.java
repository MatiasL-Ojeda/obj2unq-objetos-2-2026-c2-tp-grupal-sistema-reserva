package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoBooleano extends ValorAtributo {
    private boolean valorDeVerdad;

    public ValorAtributoBooleano(boolean valorDeVerdad) {
        this.valorDeVerdad = valorDeVerdad;
    }

    @Override
    public boolean esAdmitidoPor(TipoDeAtributo tda) {
        return tda.admiteBooleano(this);
    }

    @Override
    public boolean estaVacio() {
        return false;
    }
}
