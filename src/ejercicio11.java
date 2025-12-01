// Escribe un programa que declare e inicialice una matriz de 3 x 4
// El programa debe calcular e imprimir por separado 
// la suma de los elementos de cada fila y la suma de los elementos de cada columna.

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
