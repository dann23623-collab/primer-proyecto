package animales;



public class Vaca extends Animal  {
    public Vaca(int id,String raza){
        super(id, raza);
    }

    @Override
    public void alimentar() {
       System.out.println("Se alimenta con concentrados y hierva de buena calidad");
     }

   
}
