public class StrassensMatrixMultiplicationAlgorithm {


    public static int[][] SqMatrixMultiplicationIterative(int[][] A, int[][] B){
        int n = A.length;
        int[][] C = new int[n][n]; // Creo Matriz C de Tamaño n x n

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j]; // C_ij = suma de A_ik * B_kj
                }
            }
        }
        return C;
    }

    // Método para sumar matrices
    public static int[][] addMatrices(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    // Método para restar matrices
    public static int[][] subtractMatrices(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        return C;
    }


    public static int[][] SqMatrixMultiplicationRecursive(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n]; // Creo Matriz C de Tamaño n x n
        if (n == 1) {
            C[0][0] = A[0][0] * B[0][0]; // Caso Base: Multiplico los Únicos Elementos
        } else {
            int newSize = n / 2;

            // Divido Matriz A en 4 Submatrices
            int[][] A11 = new int[newSize][newSize];
            int[][] A12 = new int[newSize][newSize];
            int[][] A21 = new int[newSize][newSize];
            int[][] A22 = new int[newSize][newSize];

            // Divido Matriz B en 4 Submatrices
            int[][] B11 = new int[newSize][newSize];
            int[][] B12 = new int[newSize][newSize];
            int[][] B21 = new int[newSize][newSize];
            int[][] B22 = new int[newSize][newSize];

            // Lleno las Submatrices de A y B
            for (int i = 0; i < newSize; i++) {
                for (int j = 0; j < newSize; j++) {
                    A11[i][j] = A[i][j];  
                    A12[i][j] = A[i][j + newSize];
                    A21[i][j] = A[i + newSize][j];
                    A22[i][j] = A[i + newSize][j + newSize];    
                    B11[i][j] = B[i][j];
                    B12[i][j] = B[i][j + newSize];
                    B21[i][j] = B[i + newSize][j];
                    B22[i][j] = B[i + newSize][j + newSize];
                }
            }

            // Realizo las 8 Multiplicaciones de Submatrices Recursivamente
            int[][] C11 = new int[newSize][newSize];
            int[][] C12 = new int[newSize][newSize];
            int[][] C21 = new int[newSize][newSize];
            int[][] C22 = new int[newSize][newSize];

            C11 = addMatrices(SqMatrixMultiplicationRecursive(A11, B11), SqMatrixMultiplicationRecursive(A12, B21)); // C11 = A11*B11 + A12*B21
            C12 = addMatrices(SqMatrixMultiplicationRecursive(A11, B12), SqMatrixMultiplicationRecursive(A12, B22)); // C12 = A11*B12 + A12*B22
            C21 = addMatrices(SqMatrixMultiplicationRecursive(A21, B11), SqMatrixMultiplicationRecursive(A22, B21)); // C21 = A21*B11 + A22*B21
            C22 = addMatrices(SqMatrixMultiplicationRecursive(A21, B12), SqMatrixMultiplicationRecursive(A22, B22)); // C22 = A21*B12 + A22*B2

            // Combino las 4 Submatrices Resultantes en la Matriz C
            for (int i = 0; i < newSize; i++) {
                for (int j = 0; j < newSize; j++) {
                    C[i][j] = C11[i][j];
                    C[i][j + newSize] = C12[i][j];
                    C[i + newSize][j] = C21[i][j];
                    C[i + newSize][j + newSize] = C22[i][j];
                }
            }
        }
        return C;
    }

    public static int[][] StrassenMethod(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n]; // Creo Matriz C de Tamaño n x n
        if (n == 1) {
            C[0][0] = A[0][0] * B[0][0];
        } else {
            int newSize = n / 2;
            
            // Divido Matriz A en 4 Submatrices
            int[][] A11 = new int[newSize][newSize];
            int[][] A12 = new int[newSize][newSize];
            int[][] A21 = new int[newSize][newSize];
            int[][] A22 = new int[newSize][newSize];
            
            // Divido Matriz B en 4 Submatrices
            int[][] B11 = new int[newSize][newSize];
            int[][] B12 = new int[newSize][newSize];
            int[][] B21 = new int[newSize][newSize];
            int[][] B22 = new int[newSize][newSize];
            
            // Lleno las Submatrices de A y B
            for (int i = 0; i < newSize; i++) {
                for (int j = 0; j < newSize; j++) {
                    A11[i][j] = A[i][j];
                    A12[i][j] = A[i][j + newSize];
                    A21[i][j] = A[i + newSize][j];
                    A22[i][j] = A[i + newSize][j + newSize];
                    
                    B11[i][j] = B[i][j];
                    B12[i][j] = B[i][j + newSize];
                    B21[i][j] = B[i + newSize][j];
                    B22[i][j] = B[i + newSize][j + newSize];
                }
            }
            
            // Calculo las 7 multiplicaciones de Strassen (en lugar de 8)
            int[][] P1 = StrassenMethod(A11, subtractMatrices(B12, B22)); // P1 = A11 * (B12 - B22)
            int[][] P2 = StrassenMethod(addMatrices(A11, A12), B22);      // P2 = (A11 + A12) * B22
            int[][] P3 = StrassenMethod(addMatrices(A21, A22), B11);      // P3 = (A21 + A22) * B11
            int[][] P4 = StrassenMethod(A22, subtractMatrices(B21, B11)); // P4 = A22 * (B21 - B11)
            int[][] P5 = StrassenMethod(addMatrices(A11, A22), addMatrices(B11, B22)); // P5 = (A11 + A22) * (B11 + B22)
            int[][] P6 = StrassenMethod(subtractMatrices(A12, A22), addMatrices(B21, B22)); // P6 = (A12 - A22) * (B21 + B22)
            int[][] P7 = StrassenMethod(subtractMatrices(A11, A21), addMatrices(B11, B12)); // P7 = (A11 - A21) * (B11 + B12)

            // Calculo las submatrices del resultado usando las P's
            int[][] C11 = addMatrices(subtractMatrices(addMatrices(P5, P4), P2), P6); // C11 = P5 + P4 - P2 + P6
            int[][] C12 = addMatrices(P1, P2);                                         // C12 = P1 + P2
            int[][] C21 = addMatrices(P3, P4);                                         // C21 = P3 + P4
            int[][] C22 = subtractMatrices(subtractMatrices(addMatrices(P5, P1), P3), P7); // C22 = P5 + P1 - P3 - P7
            
            // Combino las 4 Submatrices Resultantes en la Matriz C
            for (int i = 0; i < newSize; i++) {
                for (int j = 0; j < newSize; j++) {
                    C[i][j] = C11[i][j];
                    C[i][j + newSize] = C12[i][j];
                    C[i + newSize][j] = C21[i][j];
                    C[i + newSize][j + newSize] = C22[i][j];
                }
            }
        }
        return C;
    }

    public static void main(String[] args) {

        int[][] A = {
            {1, 2, 3, 4, 5, 6, 7, 8},
            {2, 3, 4, 5, 6, 7, 8, 1},
            {3, 4, 5, 6, 7, 8, 1, 2},
            {4, 5, 6, 7, 8, 1, 2, 3},
            {5, 6, 7, 8, 1, 2, 3, 4},
            {6, 7, 8, 1, 2, 3, 4, 5},
            {7, 8, 1, 2, 3, 4, 5, 6},
            {8, 1, 2, 3, 4, 5, 6, 7}
        };

        int[][] B = {
            {8, 7, 6, 5, 4, 3, 2, 1},
            {7, 6, 5, 4, 3, 2, 1, 8},
            {6, 5, 4, 3, 2, 1, 8, 7},
            {5, 4, 3, 2, 1, 8, 7, 6},
            {4, 3, 2, 1, 8, 7, 6, 5},
            {3, 2, 1, 8, 7, 6, 5, 4},
            {2, 1, 8, 7, 6, 5, 4, 3},
            {1, 8, 7, 6, 5, 4, 3, 2}
        };

        // Prueba del Algoritmos con Comparacion de tiempos:

        // Multiplicación Iterativa
        long startTime = System.nanoTime();
        int[][] C_iterative = SqMatrixMultiplicationIterative(A, B);
        long endTime = System.nanoTime();
        long iterativeTime = endTime - startTime;
        System.out.println("Tiempo de Ejecución Iterativa: " + iterativeTime + " ns");
        System.out.println("Resultado de la Multiplicación Iterativa:");
        for (int i = 0; i < C_iterative.length; i++) {
            for (int j = 0; j < C_iterative[0].length; j++) {
                System.out.print(C_iterative[i][j] + " ");
            }
            System.out.println();
        }

        // Multiplicación Recursiva
        long startTime2 = System.nanoTime();
        int[][] C_recursive = SqMatrixMultiplicationRecursive(A, B);
        long endTime2 = System.nanoTime();
        long recursiveTime = endTime2 - startTime2;
        System.out.println("Tiempo de Ejecución Recursiva: " + recursiveTime + " ns");
        System.out.println("Resultado de la Multiplicación Recursiva:");
        for (int i = 0; i < C_recursive.length; i++) {
            for (int j = 0; j < C_recursive[0].length; j++) {
                System.out.print(C_recursive[i][j] + " ");
            }
            System.out.println();
        }


        // Multiplicación con el Método de Strassen
        long startTime3 = System.nanoTime();
        int[][] C_strassen = StrassenMethod(A, B);
        long endTime3 = System.nanoTime();
        long strassenTime = endTime3 - startTime3;
        System.out.println("Tiempo de Ejecución Strassen: " + strassenTime +    " ns");
        System.out.println("Resultado de la Multiplicación con Strassen:");
        for (int i = 0; i < C_strassen.length; i++) {
            for (int j = 0; j < C_strassen[0].length; j++) {
                System.out.print(C_strassen[i][j] + " ");   
            }
            System.out.println();
        }
    }
}
