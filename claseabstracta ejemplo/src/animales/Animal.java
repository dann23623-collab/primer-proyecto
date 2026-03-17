package animales;

import interfaces.Vendible;

public abstract class Animal implements Vendible{
    protected String raza;
    protected int edad;
    protected int peso;
    protected int id;
    protected int precio;

     @Override
    public double calcularPrecio() {
        double precioTotal=precio*edad*(0.5*peso);
        return precioTotal;
    }

    @Override
    public String getDetalle() {
         return " Id=" + id +"raza=" + raza + ", peso=" + peso +  ", precio=" +this.calcularPrecio() ;
    }

    //constructor
    public Animal(int id,String raza){
      this.id=id;
      this.raza=raza;
    }
    //metodos abstractos
    public abstract void alimentar();
    

    //metodos normales
     @Override
    public String toString() {
        return "Animal [raza=" + raza + ", edad=" + edad + ", peso=" + peso + ", id=" + id + ", precio=" + precio + "]";
    }
   
     //getters and setters
    public String getRaza() {
        return raza;
    }

   

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

   
    
}
