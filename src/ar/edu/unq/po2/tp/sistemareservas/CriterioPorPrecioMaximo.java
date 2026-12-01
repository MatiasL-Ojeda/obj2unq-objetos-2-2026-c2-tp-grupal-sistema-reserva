package ar.edu.unq.po2.tp.sistemareservas;

public class CriterioPorPrecioMaximo implements Criterio {
    private final double precioMaximo;

    public CriterioPorPrecioMaximo(double precioMaximo) {
        this.precioMaximo = precioMaximo;
    }

    @Override
    public boolean satisface(ItemCatalogo item) {
        return item.precioFinal() <= precioMaximo;
    }
}
