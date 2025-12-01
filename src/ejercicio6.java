// Dibuja un cuadrado con relleno (*), que nos pida su tamaño por entrada a través de la clase Scanner de java.util.

// Ejemplo:
// Salida por consola:

// Introduce el número de elementos (*) del cuadrado:
// 6

// ******
// ******
// ******
// ******
// ******
// ******

import java.util.Scanner;

public class ejercicio6 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Introduce el número de elementos (*) del cuadrado:");
    int numero = scanner.nextInt();
    for (int i = 0; i < numero; i++) {

      for (int j = 0; j < numero; j++) {
        System.out.print("1");
      }
      System.out.println();

    }
    scanner.close();
  }

}
