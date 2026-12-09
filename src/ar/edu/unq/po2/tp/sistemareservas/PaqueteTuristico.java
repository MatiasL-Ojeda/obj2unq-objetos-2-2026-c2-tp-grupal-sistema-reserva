package ar.edu.unq.po2.tp.sistemareservas;

import java.util.LinkedList;
import java.util.List;

public class PaqueteTuristico extends ItemCatalogo {
    private final List<ItemCatalogo> contenidoPaquete = new LinkedList<>();
    public PaqueteTuristico(String nombre, String proveedor, Categoria categoria, double descuento) {
        super(nombre, proveedor, categoria, descuento);
    }
    @Override
    public double precioFinal(){
        return contenidoPaquete.stream().mapToDouble(ItemCatalogo::precioFinal).sum() * (1 - descuento/100);
    }
    public void addItemCatalogo(ItemCatalogo c){
        this.contenidoPaquete.add(c);
    }
}
