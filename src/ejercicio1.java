// El programa debe mostrar en pantalla la tabla de multiplicar del número que el usuario introduzca por consola, utilizando la clase Scanner de java.util.

// Ejemplo:
// Salida por consola:

// Intoduce el numero de la tabla de multiplicar:
// 8

// 8*0=0
// 8*1=8
// 8*2=16
// 8*3=24
// 8*4=32
// 8*5=40
// 8*6=48
// 8*7=56
// 8*8=64
// 8*9=72
// 8*10=80
import java.util.Scanner;

public class ejercicio1 {

  public static void main(String[] args) {

    int numero = 0;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Introduce el numero de la tabla de multiplicar:");
    numero = scanner.nextInt();
    for (int i = 0; i <= 10; i++) {
      System.out.println(numero + "*" + i + "=" + (numero * i));
    }
    scanner.close();

  }

}
