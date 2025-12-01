// Dadas 6 notas que se tienen que almacenar en un array, 
// escribir la cantidad de alumnos aprobados, condicionados (nota = 4) y suspendidos. 
// También crear 3 arrays nuevos: un array con las notas de los aprobados, otro con las notas de los condicionados 
// y el último con las notas de los suspendidos, y mostrarlos por consola.

// Ejemplo:
// Salida por consola:

// Introduce una nota: 
// 10
// Introduce una nota: 
// 4
// Introduce una nota: 
// 5
// Introduce una nota: 
// 2
// Introduce una nota: 
// 4
// Introduce una nota: 
// 7

// Han aprobado 3 alumnos con: [10, 5, 7]
// Han quedado condicionados 2 alumnos con: [4, 4]
// Han suspendido 1 alumno con: [2]
import java.util.Scanner;

public class ejercicio7 {
  public static void main(String[] args) {

    int[] notas = new int[6];
    int aprobados = 0;
    int condicionados = 0;
    int suspendidos = 0;
    int[] aprobadosArray = new int[6];
    int[] condicionadosArray = new int[6];
    int[] suspendidosArray = new int[6];
    Scanner scanner = new Scanner(System.in);

    for (int i = 0; i < notas.length; i++) {
      System.out.println("Introduce una nota: ");
      notas[i] = scanner.nextInt();
      if (notas[i] >= 5) {
        aprobados++;
        aprobadosArray[i] = notas[i];
      } else if (notas[i] == 4) {
        condicionados++;
        condicionadosArray[i] = notas[i];
      } else {
        suspendidos++;
        suspendidosArray[i] = notas[i];
      }
    }
    System.out.println("Han aprobado " + aprobados + " alumnos con: " + aprobadosArray.toString());
    System.out.println("Han quedado condicionados " + condicionados + " alumnos con: " + condicionadosArray.toString());
    System.out.println("Han suspendido " + suspendidos + " alumnos con: " + suspendidosArray.toString());
    scanner.close();
  }

}
