# Práctica de Java

Este repositorio contiene una colección de ejercicios prácticos de programación en Java, desde conceptos básicos hasta manejo de arrays y matrices.

## Ejercicio 1: Tabla de Multiplicar
**Enunciado:**
El programa debe mostrar en pantalla la tabla de multiplicar del número que el usuario introduzca por consola, utilizando la clase Scanner de java.util.

**Solución:**
```java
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
```

## Ejercicio 2: Números Pares (50-100)
**Enunciado:**
El programa debe mostrar en pantalla los números de 2 en 2, a partir del 50, hasta llegar al 100.

**Solución:**
```java
public class ejercicio2 {

  public static void main(String[] args) {

    for (int i = 50; i <= 100; i += 2) {
      System.out.println(i);
    }
  }
}
```

## Ejercicio 3: Cuenta Regresiva (100-0)
**Enunciado:**
El programa debe mostrar los números del 100 al 0, decrementándose de 4 en 4.

**Solución:**
```java
public class ejercicio3 {
  public static void main(String[] args) {
    for (int i = 100; i >= 0; i -= 4) {
      System.out.println(i);
    }
  }

}
```

## Ejercicio 4: Filtrado de Array
**Enunciado:**
De un array de un tamaño de 10 números, almacenar en otro array solo los números que estén entre 1 y 50. El nuevo array no debe contener ceros; solo deben estar los números que se encuentren entre 1 y 50 del array original.

**Solución:**
```java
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
```

## Ejercicio 5: Array Mitad Ceros y Unos
**Enunciado:**
Llenar un array de 8 posiciones con la mitad de ceros y la mitad de unos (4 ceros y 4 unos).

**Solución:**
```java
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
```

## Ejercicio 6: Cuadrado de Asteriscos
**Enunciado:**
Dibuja un cuadrado con relleno (*), que nos pida su tamaño por entrada a través de la clase Scanner de java.util.

**Solución:**
```java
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
```

## Ejercicio 7: Estadísticas de Notas
**Enunciado:**
Dadas 6 notas que se tienen que almacenar en un array, escribir la cantidad de alumnos aprobados, condicionados (nota = 4) y suspendidos. También crear 3 arrays nuevos: un array con las notas de los aprobados, otro con las notas de los condicionados y el último con las notas de los suspendidos, y mostrarlos por consola.

**Solución:**
```java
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
```

## Ejercicio 8: Rango de Números
**Enunciado:**
Se introducen dos números enteros a través de la consola, se guardan en un array, luego se almacenan todos los números comprendidos entre los dos enteros en otro array y, finalmente, se muestran por consola.

**Solución:**
```java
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
```

## Ejercicio 9: Marco de Matriz
**Enunciado:**
Primero, pide 2 números (N x M), con esos números, crea una matriz vacía (llena de 0). Crea un algoritmo que genere un marco alrededor con unos (1). Es decir, el perímetro debe estar lleno de "1". Finalmente, imprime la matriz por pantalla.

**Solución:**
```java
import java.util.Scanner;

public class ejercicio9 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Introduce un numero (N):");
    int n = scanner.nextInt();

    System.out.println("Introduce un numero (M):");
    int m = scanner.nextInt();

    int[][] frame = new int[n][m];

    for (int i = 0; i < frame.length; i++) {
      for (int j = 0; j < frame[i].length; j++) {
        if (i == 0)
          frame[i][j] = 1;
        else {
          if (j == frame[i].length - 1 || j == frame[i][1] || i == frame.length - 1) {
            frame[i][j] = 1;
          }
        }
      }
    }

    for (int i = 0; i < frame.length; i++) {
      for (int j = 0; j < frame[i].length; j++) {
        System.out.print(frame[i][j]);
      }
      System.out.println();
    }

    scanner.close();
  }
}
```

## Ejercicio 10: Buscar en Matriz
**Enunciado:**
Crea un programa que declare e inicialice una matriz de 3X3 con números enteros. Luego, pide al usuario que introduzca un número. El programa debe recorrer la matriz y contar cuántas veces aparece ese número dentro de ella. Finalmente, debe mostrar el resultado del conteo.

**Solución:**
```java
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
```

## Ejercicio 11: Suma de Filas y Columnas
**Enunciado:**
Escribe un programa que declare e inicialice una matriz de 3 x 4. El programa debe calcular e imprimir por separado la suma de los elementos de cada fila y la suma de los elementos de cada columna.

**Solución:**
```java
public class ejercicio11 {
  public static void main(String[] args) {

    int[][] matrix = { { 1, 2, 3, 4 },
        { 5, 6, 7, 8 },
        { 9, 10, 11, 12 } };
    final int ROWS = matrix.length;
    final int COLUMNS = matrix[0].length;
    int sumRow = 0;
    int sumColumn = 0;

    for (int i = 0; i < ROWS; i++) {
      sumRow = 0;
      for (int j = 0; j < COLUMNS; j++) {
        sumRow += matrix[i][j];
      }
      System.out.println("Suma de la fila " + sumRow);
    }
    for (int i = 0; i < COLUMNS; i++) {
      sumColumn = 0;
      for (int j = 0; j < ROWS; j++) {
        sumColumn += matrix[j][i];
      }
      System.out.println("Suma de la columna " + i + " " + sumColumn);
    }

  }

}
```
