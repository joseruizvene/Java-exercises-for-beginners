// Se introducen dos números enteros a través de la consola, se guardan en un array, 
// luego se almacenan todos los números comprendidos entre los dos enteros en otro array 
// y, finalmente, se muestran por consola.

// Ejemplo:
// Salida por consola:

// Introduce un número: 10
// Introduce un número: 20

// [10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20]

import java.util.Arrays;
import java.util.Scanner;

public class ejercicio8 {
  public static void main(String[] args) {
    int[] numeros = new int[2];
    int firstNumber = 0, lastNumber = 0;

    Scanner scanner = new Scanner(System.in);

    for (int i = 0; i < numeros.length; i++) {
      System.out.println("Introduce un número: ");
      numeros[i] = scanner.nextInt();
    }

    int[] sortedNumbers = Arrays.stream(numeros).sorted().toArray();
    firstNumber = sortedNumbers[0];
    lastNumber = sortedNumbers[sortedNumbers.length - 1];

    int[] finalArray = new int[lastNumber - firstNumber + (+1)];

    for (int i = 0; i < finalArray.length; i++) {
      if (i == 0) {
        finalArray[i] = firstNumber;
        firstNumber++;
      } else
        finalArray[i] = firstNumber++;
    }

    System.out.println(Arrays.toString(finalArray));
    scanner.close();
  }

}
