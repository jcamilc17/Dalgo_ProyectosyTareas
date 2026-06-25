import java.util.Scanner;

public class MajorityElementProblem {

    public static int hasMajorityElementRecursive(int[] A, int low, int high) {
        // Caso Base: Si el subarreglo tiene un solo elemento
        if (low == high) {
            return A[low];   
        }
        int mid = (low + high) / 2; // Encontrar el punto medio del subarreglo

        // Verificar recursivamente en ambas mitades
        int leftMajority = hasMajorityElementRecursive(A, low, mid);
        int rightMajority = hasMajorityElementRecursive(A, mid + 1, high);

        // Si ambos lados tienen el mismo elemento mayoritario
        if (leftMajority == rightMajority) {
            return leftMajority;
        } 

        // Contar las ocurrencias de los candidatos en el rango actual
        int leftCount = count(A, leftMajority, low, high);
        int rightCount = count(A, rightMajority, low, high);

        // Determinar si alguno de los candidatos es mayoritario
        int length = high - low + 1;
        if (leftCount > length / 2) { // Si el conteo del lado izquierdo es mayor a la mitad del tamaño del subarreglo
            return leftMajority;
        } else if (rightCount > length / 2) { // Si el conteo del lado derecho es mayor a la mitad del tamaño del subarreglo
            return rightMajority;
        } else {
            return -1; // No hay elemento mayoritario
        }

    }

    public static int count(int[] A, int candidate, int low, int high) {
        int count = 0;
        for (int i = low; i <= high; i++) {
            if (A[i] == candidate) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        // Casos de prueba predefinidos
        int[][] testCases = {
            {2, 2, 1, 1, 1, 2, 2},
            {3, 3, 4, 2, 4, 4, 2, 4, 4},
            {1, 2, 3, 4, 5},
            {7, 7, 7, 7, 3, 7, 7}
        };
        
        // Selección de caso de prueba
        System.out.println("Seleccione el caso de prueba:");
        System.out.println("1. Array = {2, 2, 1, 1, 1, 2, 2}");
        System.out.println("2. Array = {3, 3, 4, 2, 4, 4, 2, 4, 4}");
        System.out.println("3. Array = {1, 2, 3, 4, 5}");
        System.out.println("4. Array = {7, 7, 7, 7, 3, 7, 7}");
        System.out.print("Opción: ");
        
        int caseOption = scanner.nextInt();
        
        if (caseOption < 1 || caseOption > 4) {
            System.out.println("Opción inválida");
            scanner.close();
            return;
        }
        
        int[] array = testCases[caseOption - 1];
        
        System.out.print("\nArray seleccionado: {");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("}\n");
        
        int result = hasMajorityElementRecursive(array, 0, array.length - 1);
        
        if (result != -1) {
            System.out.println("El elemento mayoritario es: " + result);
        } else {
            System.out.println("No hay elemento mayoritario.");
        }
        
        scanner.close();
    }

}
