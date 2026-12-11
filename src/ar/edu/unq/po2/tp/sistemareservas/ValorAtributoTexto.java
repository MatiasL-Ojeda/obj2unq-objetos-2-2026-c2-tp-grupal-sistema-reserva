package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoTexto extends ValorAtributo {
    private String texto;

    public ValorAtributoTexto(String texto) {
        this.texto = texto;
    }
    @Override
    public boolean esAdmitidoPor(TipoDeAtributo tda) {
        return tda.admiteTexto(this);
    }

    @Override
    public boolean estaVacio() {
        return texto == null || texto.isEmpty();
    }
}
