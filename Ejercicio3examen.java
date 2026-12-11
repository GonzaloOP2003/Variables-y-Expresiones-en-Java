import java.util.Random;

public class Ejercicio3examen {
    public static void main(String[] args) {
     
    Random random = new Random();
    int [] []  dados = new int [10][2];

     int iguales = 0;
     int distinto = 0;
     int primeroMayor = 0;
      // Se usa para generar las 10 tiradas
     for (int i = 0; i < dados.length; i++) {
         dados [i][0] = random.nextInt(5) + 1;
         dados [i][1] = random.nextInt(5) + 1;

         if (dados [i][0] == dados [i][1]) {
              iguales++;
         } else {
            distinto++;
         }

         if (dados[i][0] > dados[i][1]) {
            primeroMayor++;
         }
     }
    
     System.out.println("DATOS: ");
     System.out.println("Tirada iguales :" + iguales);
     System.out.println("Tirada distinta :" + distinto);
     System.out.println("Tirada mayor :" + primeroMayor);

    }
}
