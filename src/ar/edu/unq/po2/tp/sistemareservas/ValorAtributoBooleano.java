package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoBooleano implements ValorAtributo{
    private final Boolean valor;

    public ValorAtributoBooleano(Boolean valor) {
        this.valor = valor;
    }

    @Override
    public boolean esCompatibleCon(TipoAtributo tipo) {
        return tipo.validarBooleano(valor);
    }

    @Override
    public Object valorDelAtributo() {
        return valor;
    }
}
