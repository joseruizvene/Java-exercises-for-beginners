// De un array de un tamaño de 10 números, almacenar en otro array solo los números que estén entre 1 y 50. El nuevo array no debe contener ceros; solo deben estar los números que se encuentren entre 1 y 50 del array original.

// Ejemplo:

// int[] array = [40, 34, 80, 60, 90, 99, 51, 22, 11, 67, 101];
// int[] cleanedArray = [80, 60, 90, 99, 51];
import java.util.ArrayList;

public class ejercicio4 {
  public static void main(String[] args) {
    int[] array = { 40, 34, 80, 60, 90, 99, 51, 22, 11, 67, 101 };
    ArrayList<Integer> cleanedArray = new ArrayList<>();
    for (int i = 0; i < array.length; i++) {
      if (array[i] >= 1 && array[i] <= 50) {
        cleanedArray.add(array[i]);
      }
    }
    System.out.println("Array original: ");
    for (int i = 0; i < array.length; i++) {
      System.out.print(array[i] + " ");
    }
    System.out.println();
    System.out.println("Array limpio");
    for (Integer num : cleanedArray) {
      System.out.print(num + " ");
    }

  }
}
