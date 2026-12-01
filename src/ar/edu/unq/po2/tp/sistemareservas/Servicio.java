package ar.edu.unq.po2.tp.sistemareservas;

public class Servicio extends ItemCatalogo {

    private double precioBase;     // El precio base del servicio/paquete sin el descuento
    public Servicio(String nombre, String proveedor, Categoria categoria, double precioBase, double descuento) {
        super(nombre, proveedor,categoria, descuento);
        this.precioBase = precioBase;
    }
    @Override
    public double precioFinal(){
        return this.precioBase * (100 - this.descuento) / 100;
    }
    public void setPrecioBase(double precioBase){this.precioBase = precioBase;}
}
