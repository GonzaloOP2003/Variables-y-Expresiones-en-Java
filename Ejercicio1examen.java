import java.util.Scanner;

public class Ejercicio1examen {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); 

        int chocolateBlanco = 15;
        int chocolatenegro = 14;
        int manzana = 18;
        int pionono = 16;
        double nata = 2.50 ;
        double escrituranombre = 2.75;
        double total = 0;
        String sabor;
       
        
        do {
            System.out.println("Elija sabor: chocolate, manzana, pionono: "); 
            sabor = sc.next();
        } while (!sabor.equals("chocolate") && !sabor.equals("manzana") && !sabor.equals("pionono"));

        if (sabor.equals("manzana"))
            total = total + manzana;

        else if (sabor.equals("pionono"))
            total = total + pionono;

        else if  (sabor.equals("chocolate"))
           
        do {
            System.out.println("Que chocolate desea?, blanco, negro : "); 
            sabor = sc.next();
        } while (!sabor.equals("blanco") && !sabor.equals("negro"));

        if(sabor.equals("blanco"))
            total = total + chocolateBlanco;

        else 
            total = total + chocolatenegro;

          do {
            System.out.println("Quiere nata?, si, no : "); 
            sabor = sc.next();
        } while (!sabor.equals("si") && !sabor.equals("no"));

        if(sabor.equals("si"))
            total = total + nata;

         do {
            System.out.println("Quieres personalizar nombre?, si, no : "); 
            sabor = sc.next();
        } while (!sabor.equals("si") && !sabor.equals("no"));
          if(sabor.equals("si")) 
            total = total + escrituranombre;

          System.out.println("Total: " + total);
}


  }  

