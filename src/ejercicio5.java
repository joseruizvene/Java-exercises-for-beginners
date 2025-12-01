// Llenar un array de 8 posiciones con la mitad de ceros y la mitad de unos (4 ceros y 4 unos).

// Ejemplo:
// int[] array = [0, 0, 0, 0, 1, 1, 1, 1];

public class ejercicio5 {
  public static void main(String[] args) {
    int[] array = new int[8];

    for (int i = 0; i < array.length; i++) {
      array[i] = i < array.length / 2 ? 0 : 1;
    }

    System.out.print("Array: [");
    for (int i = 0; i < array.length; i++) {
      System.out.print(array[i]);
      if (i < array.length - 1) {
        System.out.print(", ");
      }
    }
    System.out.println("]");
  }
}
