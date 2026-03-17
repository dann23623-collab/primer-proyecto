import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import animales.*;
import interfaces.Vendible;
import productos.*;
public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       List<Vendible> ventas= new ArrayList<>();
       List<Producto> productos=new ArrayList<>();
       List<Animal> animales=new ArrayList<>();
       int opcion=-1;
       //menu inicial
        System.out.println("""
                
                """);
       do{
        System.out.println("""
            -----------------------------------
             Gestión granja
             -----------------------------------  
            1.Agregar productos
            2.Agregar animales
            3.Gestionar Ventas
            4.Mostrar informe
            0.salir
            ----------------------------------
                         
                """);
         System.out.print("Elija una opción: ");       
         opcion=sc.nextInt();
         switch (opcion) {
            case 1:
                System.out.println("----------------------------");
                System.out.println("Agregar productos");
                agregarProducto( sc,productos);
                break;
            case 2:
                System.out.println("Agreagar animales");
                break;  
            case 3:
                System.out.println("Gestionar ventas");
                break; 
            case 4:
                System.out.println("Mostrar informes");
                break;
            case 0:
                System.out.println("saliendo...");
                break;       
         
            default:
                System.out.println("opcion no valida");
                break;
         }       
         

       }while(opcion!=0);

       
    }

    public static void agregarProducto(Scanner sc,List<Producto> productos){
        int opcion=0;
        do{
         System.out.println("""
            --------------------------
            Elija el tipo de producto que desea agregar
            1.Vegetales
            2.Lacteos
            0.salir
                """);
            System.out.print("opcion: ");
            opcion=sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Codigo:");
                    int codigo=sc.nextInt();
                    System.out.print("\n Nombre:");
                    sc.nextLine();
                    String nombre=sc.nextLine();
                    System.out.print("\n Precio base:");
                    Double precio=sc.nextDouble();
                    System.out.print("\n Peso:");
                    int peso=sc.nextInt();
                    Producto vegetal=new Vegetal(codigo,nombre);
                    vegetal.setPeso(peso);
                    vegetal.setPrecioBase(precio);
                    productos.add(vegetal);
                    
                    break;
            
                default:
                    break;
            }
        }while(opcion!=0);
        System.out.println("__________________________");
        System.out.println("Listado de productos: ");
        for (Producto producto : productos) {
            System.out.println(producto.getDetalle());
            
        }
        System.out.println("__________________________");
           
    }
}
