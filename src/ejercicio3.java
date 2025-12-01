// El programa debe mostrar los números del 100 al 0, decrementándose de 4 en 4

// Ejemplo:
// Salida por consola:

// 100
// 96
// 92
// 88
// 84
// 80
// 76
// 72
// ...
// 0

public class ejercicio3 {
  public static void main(String[] args) {
    for (int i = 100; i >= 0; i -= 4) {
      System.out.println(i);
    }
  }

}
