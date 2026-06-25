public class DeterminantCalculator {

    public static double calculateDetRecursive(int[][] A) {
        int n = A.length;
        double det = 0.0;

        if (n != A[0].length) { // La matriz no es cuadrada
            throw new IllegalArgumentException("Matrix must be square.");
        }

        if (n == 1) { // 1x1 Matriz
            return A[0][0];
        }else if (n == 2) { // 2x2 Matriz
            return A[0][0] * A[1][1] - A[0][1] * A[1][0]; // A00*A11 - A01*A10
        } else {
            for (int col = 0; col < n; col++){
                // Submatriz excluyendo la primera fila y la columna 'col'
                int[][] subMatrix = new int[n - 1][n - 1]; // Crear Submatriz
                for (int i = 1; i < n; i++) {
                    int subCol = 0; // Índice de columna para la submatriz
                    for (int j = 0; j < n; j++) {
                        if (j == col) continue; // Saltar la columna actual
                        subMatrix[i - 1][subCol] = A[i][j]; // Llenar Submatriz valores
                        subCol++; // Incrementar Índice de columna para la submatriz
                    }
                }
                det += Math.pow(-1, col) * A[0][col] * calculateDetRecursive(subMatrix); // Determinante = Σ (-1)^col * A[0][col] * det(subMatrix)
            }
        }
        return det;
    }

    public static double calculateDetGaussJordan(int[][] A) {
        int n = A[0].length;
        int [][] idMatrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            idMatrix[i][i] = 1; // Crear Matriz Identidad
        }
        for (int i=0; i < n; i++) {
            int a = A[i][i]; // Coeficiente del Pivote
            for (int j = i + 1; j < n; j++) {
                int b = A[j][i]; // Coeficiente de la fila a eliminar
                rowOperation(A[j], a, -b, A[i]); // Operacion de fila para eliminar el coeficiente
                rowOperation(idMatrix[j], a, -b, idMatrix[i]); // Aplicar la misma operacion a la matriz identidad
            }
        }
        int c = 1; // Producto de la diagonal principal de A
        for (int i = 0; i < n; i++) {
            c *= A[i][i]; // Producto de los elementos de la diagonal principal
        }
        int q = 1; // Producto de la diagonal principal de la matriz identidad transformada
        for (int i = 0; i < n; i++) {
            q *= idMatrix[i][i]; // Producto de los elementos de la diagonal principal de la matriz identidad transformada
        }
        double det = (double) c / q; // Determinante = Producto de la diagonal principal de A / Producto de la diagonal principal de la matriz identidad transformada

        return det;
    }

    public static void rowOperation(int[] row, int factor, int subtractFactor, int[] baseRow) {
        for (int j = 0; j < row.length; j++) {
            row[j] = row[j] * factor + subtractFactor * baseRow[j];
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {3, 1, -2},
            {2, 2, 2},
            {5, 0, -1}
        };

        double determinant = calculateDetRecursive(matrix);
        System.out.println("Determinant: " + determinant);

        double determinantGaussJordan = calculateDetGaussJordan(matrix);
        System.out.println("Determinant (Gauss-Jordan): " + determinantGaussJordan);
    }

}
