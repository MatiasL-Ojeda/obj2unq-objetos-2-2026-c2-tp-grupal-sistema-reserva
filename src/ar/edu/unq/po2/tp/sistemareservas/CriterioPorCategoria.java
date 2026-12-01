package ar.edu.unq.po2.tp.sistemareservas;

public class CriterioPorCategoria implements Criterio {
    private final Categoria categoria;

    public CriterioPorCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean satisface(ItemCatalogo item) {
        return item.getCategoria() == categoria;
    }
}
