package ar.edu.unq.po2.tp.sistemareservas;


import java.util.LinkedList;
import java.util.List;

public abstract class ItemCatalogo {
    protected static int generadorId;// Evita que se repitan ids al ser variable global. (Se aceptan otras soluciones)
    protected int codigo;
    protected String nombre;         // Nombre del servicio/paquete
    protected String proveedor;      // El proveedor
    protected Categoria categoria;   // Categoria del servicio/paquete
    protected double descuento;      // El porcentaje de descuento.
    protected boolean disponible = true;
    protected List<AtributoDefinido> atributosDefinidos = new LinkedList<>(); // Lista de atributos dinamicos definidos.

    public ItemCatalogo(String nombre, String proveedor, Categoria categoria, double descuento){
        this.codigo = this.getGeneradorId();
        this.nombre = nombre;
        this.proveedor = proveedor;
        this.categoria = categoria;
        this.descuento = descuento;
    }
    //Generador de ids que se modifica cada que se crea un nuevo servicio/paquete
    private int getGeneradorId (){
        generadorId++;
        return generadorId;
    }
    public abstract double precioFinal();
    public String getNombre(){return nombre;}
    public String getProveedor(){return proveedor;}
    public Categoria getCategoria(){return categoria;}
    public int getCodigo(){return codigo;}
    public boolean tieneDisponibilidad(){return disponible;}
    public void setDisponibilidad(boolean disponible){this.disponible = disponible;}
    public void agregarAtributo(AtributoDefinido atributo){this.atributosDefinidos.add(atributo);}
    //Valida todos los atributos dinamicos y fijos obligatorios
    public boolean validar(){
        // El codigo no puede ser menor a 1, por lo que igualarlo a 0 comprueba que no se le dio un valor.
        if(codigo == 0){
            return false;
        }
        //Comprueba que el nombre no sea nulo o una cadena de espacios.
        if(nombre == null || nombre.trim().isEmpty()){
            return false;
        }
        //Verifica la validez de todos los atributos dinamicos definidos.
        return atributosDefinidos.stream().allMatch(AtributoDefinido::esValido);
    }
}
