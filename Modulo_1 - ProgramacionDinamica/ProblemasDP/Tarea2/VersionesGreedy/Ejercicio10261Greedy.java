import java.util.*;

public class Ejercicio10261Greedy {
    
    public static void greedyFerryLoading(int ferryLength, List<Integer> cars) {
        int capacity = ferryLength * 100; // convertir a cm
        int port = 0;
        int starboard = 0;
        List<String> assignment = new ArrayList<>();
        int carsLoaded = 0;
        
        // Greedy: asignar cada auto al lado con mas espacio disponible
        for (int car : cars) {
            int portSpace = capacity - port;
            int starboardSpace = capacity - starboard;
            
            if (portSpace >= car && portSpace >= starboardSpace) {
                port += car;
                assignment.add("port");
                carsLoaded++;
            } else if (starboardSpace >= car) {
                starboard += car;
                assignment.add("starboard");
                carsLoaded++;
            } else {
                break; // no cabe en ningun lado
            }
        }
        
        // Imprimir resultado
        System.out.println(carsLoaded);
        for (String side : assignment) {
            System.out.println(side);
        }
    }
    
    public static void main(String[] args) {
        // Ejemplo 1: Greedy FUNCIONA
        System.out.println("=== Ejemplo 1: Greedy FUNCIONA ===");
        List<Integer> cars1 = Arrays.asList(5000, 5000);
        greedyFerryLoading(100, cars1);
        System.out.println("DP esperado: 2 autos\n");
        
        // Ejemplo 2: Greedy FUNCIONA
        System.out.println("=== Ejemplo 2: Greedy FUNCIONA ===");
        List<Integer> cars2 = Arrays.asList(2000, 2000, 2000);
        greedyFerryLoading(50, cars2);
        System.out.println("DP esperado: 3 autos\n");
        
        // Ejemplo 3: Greedy FALLA
        System.out.println("=== Ejemplo 3: Greedy FALLA ===");
        List<Integer> cars3 = Arrays.asList(6000, 6000, 5000, 4000);
        greedyFerryLoading(100, cars3);
        System.out.println("DP esperado: 3 autos\n");
        
        // Ejemplo 4: Greedy FALLA
        System.out.println("=== Ejemplo 4: Greedy FALLA ===");
        List<Integer> cars4 = Arrays.asList(9000, 6000, 5000, 4000);
        greedyFerryLoading(100, cars4);
        System.out.println("DP esperado: 3 autos\n");
    }
}
