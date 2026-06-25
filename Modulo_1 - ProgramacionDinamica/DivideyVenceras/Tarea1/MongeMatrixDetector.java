import java.util.Scanner;

public class MongeMatrixDetector {

    public static boolean isMongeMatrixIterative(int[][] A) {
        int m = A.length; // Sacamos la dimension de filas
        if (m == 0) { // Caso Base de matriz vacia
            return true;
        }
        int n = A[0].length; // Sacamos la dimension de columnas
        for (int i = 0; i < m - 1; i++) { // Recorremos filas hasta la 
            for (int j = 0; j < n - 1; j++) { // Recorremos columnas hasta la
                if (A[i][j] + A[i + 1][j + 1] > A[i][j + 1] + A[i + 1][j]) { // Chequeo Teorema Matrices de Monge (A[i][j] + A[i+1][j+1] <= A[i][j+1] + A[i+1][j])
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isMongeMatrixRecursive(int[][] A, int i, int j) {
        int m = A.length; // Sacamos la dimension de filas
        int n = A[0].length; // Sacamos la dimension de columnas

        if (i >= m - 1) { 
            return true; // Caso base: hemos revisado todas las filas
        } else if (j >= n - 1) {
            return isMongeMatrixRecursive(A, i + 1, 0); // Pasamos a la siguiente fila
        } else {
            if (A[i][j] + A[i + 1][j + 1] > A[i][j + 1] + A[i + 1][j]) { // Chequeo Teorema Matrices de Monge (A[i][j] + A[i+1][j+1] <= A[i][j+1] + A[i+1][j])
                return false;
            }
            return isMongeMatrixRecursive(A, i, j + 1); // Recurro a la siguiente columna
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        // Casos de prueba predefinidos
        int[][][] testCases = {
            {
                {10, 17, 13, 28, 23},
                {17, 22, 16, 29, 23},
                {24, 28, 22, 34, 24},
                {11, 13, 6, 17, 7},
                {45, 44, 32, 37, 23},
                {36, 33, 19, 21, 6},
                {75, 66, 51, 53, 34}
            },
            {
                {10, 5, 3, 2},
                {8, 12, 7, 4},
                {6, 9, 15, 11},
                {4, 6, 10, 20}
            },
            {
                {5, 8, 10, 15},
                {7, 10, 12, 16},
                {9, 12, 14, 18},
                {11, 14, 16, 20}
            },
            {
                {2, 3, 5},
                {4, 5, 7},
                {6, 7, 9}
            }
        };
        
        // Selección de caso de prueba
        System.out.println("Seleccione el caso de prueba:");
        System.out.println("1. Matriz 7x5 (Monge)");
        System.out.println("2. Matriz 4x4 (No Monge)");
        System.out.println("3. Matriz 4x4 (Monge)");
        System.out.println("4. Matriz 3x3 (Monge)");
        System.out.print("Opción: ");
        
        int caseOption = scanner.nextInt();
        
        if (caseOption < 1 || caseOption > 4) {
            System.out.println("Opción inválida");
            scanner.close();
            return;
        }
        
        int[][] matrix = testCases[caseOption - 1];
        
        System.out.println("\nMatriz seleccionada:");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j]);
                if (j < matrix[i].length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
        
        // Selección de método
        System.out.println("\nSeleccione el método:");
        System.out.println("1. Iterativo");
        System.out.println("2. Recursivo");
        System.out.print("Opción: ");
        
        int methodOption = scanner.nextInt();
        
        boolean result;
        
        if (methodOption == 1) {
            result = isMongeMatrixIterative(matrix);
            System.out.println("\nResultado Iterativo: " + result);
        } else if (methodOption == 2) {
            result = isMongeMatrixRecursive(matrix, 0, 0);
            System.out.println("\nResultado Recursivo: " + result);
        } else {
            System.out.println("Opción inválida");
            scanner.close();
            return;
        }
        
        if (result) {
            System.out.println("La matriz SÍ es Monge.");
        } else {
            System.out.println("La matriz NO es Monge.");
        }
        
        scanner.close();
    }

}
