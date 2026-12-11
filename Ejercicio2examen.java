import java.util.Scanner;

public class Ejercicio2examen {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      int num1;
      int num2;

      do { 
          System.out.println("Introduce 2 numeros");
      num1 = sc.nextInt();
      num2 = sc.nextInt();
      } while (num1 == num2);

      if (num1 < num2){
           for (int i = num1; i <= num2; i++) {
            if ( i % 2 == 0) {
                System.out.println(i + ", ");
            }
        }
      } else {
       for (int i = num2; i <= num1; i++) {
            if ( i % 2 == 0) {
                System.out.println(i + ", ");
            }
        }
      }
        
      sc.close();
  }    
}
