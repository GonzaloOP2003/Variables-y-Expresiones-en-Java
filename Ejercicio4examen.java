import java.util.Random;
import java.util.Scanner;

public class Ejercicio4examen {
    public static void main(String[] args) {
        
     Random random = new Random();
     Scanner sc = new Scanner(System.in);     
     
     int estacion = 0;
     int minimo = 0;
     int maximo = 0;
     int soleadoNublado = 0;
     int tempMin = 0;
     int tempMax = 0;
     String cielo = "";

     System.out.println("1. Primavera");
     System.out.println("2. Verano");
     System.out.println("3. Otoño");
     System.out.println("4. Invierno");
     System.out.print("Seleccione la estación del año del 1-4: ");

     estacion = sc.nextInt();
      switch (estacion) {
          case 1:
              minimo = 15;
              maximo = 30;
              soleadoNublado = 80;
              break;
          

            case 2:
              minimo = 25;
              maximo = 45;
              soleadoNublado = 60;
              break;

          

            case 3:
              minimo = 20;
              maximo = 30;
              soleadoNublado = 40;
              break;
          
            case 4:
              minimo = 0;
              maximo = 25;
              soleadoNublado = 20;
              break;
          default:
      }
          do { tempMin = (int) (Math.random() * (maximo - minimo + 1)) + minimo;
               tempMax = (int) (Math.random() * (maximo - minimo + 1)) + minimo;
          } while (tempMin > tempMax);
          // Para que salga verdadero continuamente, pero si sale 5 > 6 es falso porque la temperatura minima no es la mas
          // grande. El bucle no termina hasta ser un false  

          if ((int) (Math.random() * 100) < soleadoNublado) {
            cielo = "Soleado";
        } else {
            cielo = "Nublado";
        }
        System.out.println("Temperatura mínima: " + tempMin + "ºC");
        System.out.println("Temperatura maximo: " + tempMax + "ºC");
        System.out.println(cielo);
   }
}
