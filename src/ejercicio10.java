
// Crea un programa que declare e inicialice una matriz de 3X3 con números enteros. 
// Luego, pide al usuario que introduzca un número. 
// El programa debe recorrer la matriz y contar cuántas veces aparece ese número dentro de ella. 
// Finalmente, debe mostrar el resultado del conteo.
import java.util.Scanner;

public class ejercicio10 {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    int[][] matrix = { { 1, 5, 4 }, { 2, 6, 7 }, { 3, 8, 9 } };
    int count = 0;
    int number = 0;
    System.out.println("Introduce un número: ");
    number = scanner.nextInt();
    // for each
    for (int[] row : matrix) {
      for (int num : row) {
        if (num == number) {
          count++;
        }
      }
    }

    System.out.println("El número " + number + " aparece " + count + " veces en la matriz.");
    scanner.close();
  }
}
