package productos;

import interfaces.Vendible;

public abstract class Producto implements Vendible {
    protected int codigo;
    protected String nombre;
    protected int peso;
    protected String descripcion;
    protected double precioBase;
   //constructor
   public Producto(int codigo,String nombre){
    this.nombre=nombre;
    this.codigo=codigo;
   }
    @Override
    public double calcularPrecio() {
       return precioBase*peso/450;
    }

    @Override
    public String getDetalle() {
        return "codigo ="+codigo+", nombre=" + nombre + ", peso=" + peso  + ", precio venta="+this.calcularPrecio();
    }

   

    //to String
    @Override
    public String toString() {
        return "Producto [nombre=" + nombre + ", peso=" + peso + ", descripcion=" + descripcion + ", precioBase="
                + precioBase + "]";
    }
    //getters and setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int peso) {
        this.peso = peso;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public double getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    
}
