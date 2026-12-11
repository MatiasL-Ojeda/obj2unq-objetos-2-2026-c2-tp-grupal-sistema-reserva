package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoTransporte extends ValorAtributo {
    private MetodoTraslado transporte;

    public ValorAtributoTransporte(MetodoTraslado transporte) {
        this.transporte = transporte;
    }

    @Override
    public boolean esAdmitidoPor(TipoDeAtributo tda) {
        return tda.admiteTransporte(this);
    }

    @Override
    public boolean estaVacio() {
        return transporte == null;
    }
}
