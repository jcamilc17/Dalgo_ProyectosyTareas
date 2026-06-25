public class MaximumSubarrayProblem {

    public static class Result {
        public int leftIndex;
        public int rightIndex;
        public int sum;

        public Result(int leftIndex, int rightIndex, int sum) {
            this.leftIndex = leftIndex;
            this.rightIndex = rightIndex;
            this.sum = sum;
        }
    }

    public static Result MaxCrossingSubArray(int[] A, int low, int high) {
        int mid = ((low + high) / 2); // Saco Índice de la mitad del Arreglo
        
        int leftSum = Integer.MIN_VALUE; // Pongo sumIzq = -∞
        int maxLeft = mid; // Índice del Máximo Subarreglo Izquierdo
        int sum = 0;
        for (int i = mid; i >= low; i--) { // Recorro Mitad Izquierda de Arreglo
            sum = sum + A[i]; // Sumo Elementos
            if (sum > leftSum) { // Si Suma Parcial > sumIzq
                leftSum = sum; // Actualizo sumIzq
                maxLeft = i; // Actualizo Índice Izquierdo
            }
        }

        int rightSum = Integer.MIN_VALUE; // Pongo sumDer = -∞
        int maxRight = mid + 1; // Índice del Máximo Subarreglo Derecho
        sum = 0;
        for (int j = mid + 1; j <= high; j++) { // Recorro Mitad Derecha de Arreglo
            sum = sum + A[j]; // Sumo Elementos
            if (sum > rightSum) { // Si Suma Parcial > sumDer
                rightSum = sum; // Actualizo sumDer
                maxRight = j; // Actualizo Índice Derecho
            }
        }

        Result result = new Result(maxLeft, maxRight, leftSum + rightSum); 

        return result;
    }

    public static Result MaxSubArray(int[] A, int low, int high) {
        if (low == high) { // Caso Base: Arreglo tiene una posición
            return new Result(low, low, A[low]);
        } else{
            int mid = ((low + high) / 2); // Saco Índice de la mitad del Arreglo
            Result leftResult = MaxSubArray(A, low, mid); // Llamada Recursiva a Mitad Izquierda
            Result rightResult = MaxSubArray(A, mid + 1, high); // Llamada Recursiva a Mitad Derecha
            Result crossResult = MaxCrossingSubArray(A, low, high); // Llamada a la Función de Maximo Subarreglo Cruzado (osea interseccion de ambas mitades)

            if (leftResult.sum >= rightResult.sum && leftResult.sum >= crossResult.sum) { // Si suma Izquierda es la Mayor a Derecha y Cruce
                return leftResult;
            } else if (rightResult.sum >= leftResult.sum && rightResult.sum >= crossResult.sum) { // Si suma Derecha es la Mayor a Izquierda y Cruce
                return rightResult;
            } else { // Si suma Cruce es la Mayor a Izquierda y Derecha
                return crossResult;
            }
        }
    }

    public static Result MaxSubArrayBruteForce(int[] A) {
        int maxSum = Integer.MIN_VALUE;
        int leftIndex = 0;
        int rightIndex = 0;

        for (int i = 0; i < A.length; i++) {
            int currentSum = 0;
            for (int j = i; j < A.length; j++) {
                currentSum += A[j];
                if (currentSum > maxSum) {
                    maxSum = currentSum;
                    leftIndex = i;
                    rightIndex = j;
                }
            }
        }

        return new Result(leftIndex, rightIndex, maxSum);
    }

    public static void main(String[] args) {
        // Prueba del Algoritmo
        int[] A = {-2,1,-3,4,-1,2,1,-5,4};
        Result result = MaxSubArray(A, 0, A.length - 1);
        System.out.println("Maximum Subarray: Left Index = " + result.leftIndex + ", Right Index = " + result.rightIndex + ", Sum = " + result.sum);

        // 1) Que retorna MaxSubArray cuando el arreglo tiene todos sus elementos negativos?
        System.out.println("1) Que retorna MaxSubArray cuando el arreglo tiene todos sus elementos negativos?");
        int[] B = {-8, -3, -6, -2, -5};
        Result resultB = MaxSubArray(B, 0, B.length - 1);
        System.out.println("Maximum Subarray (All Negative): Left Index = " + resultB.leftIndex + ", Right Index = " + resultB.rightIndex + ", Sum = " + resultB.sum);
        System.out.println("Retorna el subarreglo con el valor menos negativo (Mas cercano a 0).");

        // 2) Escriba el metodo de fuerza bruta para el problema del maximo subarreglo y compare su complejidad con la del algoritmo divide y venceras.
        System.out.println("2) Escriba el metodo de fuerza bruta para el problema del maximo subarreglo y compare su complejidad con la del algoritmo divide y venceras.");
        Result resultBruteForce = MaxSubArrayBruteForce(A);
        System.out.println("Brute Force Maximum Subarray: Left Index = " + resultBruteForce.leftIndex + ", Right Index = " + resultBruteForce.rightIndex + ", Sum = " + resultBruteForce.sum);

        // 3) Haga una comparacion de tiempos de ejecucion entre ambos algoritmos (Recursivo y Exhaustivo) para arreglos de diferentes tamaños.
        System.out.println("3) Haga una comparacion de tiempos de ejecucion entre ambos algoritmos (Recursivo y Exhaustivo) para arreglos de diferentes tamaños.");
        int size = 100;
        int[] largeArray = new int[size];
        for (int i = 0; i < size; i++) {
            largeArray[i] = (int)(Math.random() * 200) - 100; // Valores aleatorios entre -100 y 100
        }
        long startTime = System.nanoTime();
        MaxSubArray(largeArray, 0, largeArray.length - 1);
        long endTime = System.nanoTime();
        long divideAndConquerTime = endTime - startTime;
        System.out.println("Divide and Conquer Time for size " + size + ": " + divideAndConquerTime + " ns");
        startTime = System.nanoTime();
        MaxSubArrayBruteForce(largeArray);
        endTime = System.nanoTime();
        long bruteForceTime = endTime - startTime;
        System.out.println("Brute Force Time for size " + size + ": " + bruteForceTime + " ns");    
    }

}
