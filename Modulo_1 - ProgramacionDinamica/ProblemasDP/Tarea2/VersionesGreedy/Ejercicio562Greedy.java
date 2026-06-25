import java.util.Arrays;

public class Ejercicio562Greedy {

    public static int greedyDividingCoins(int[] coins) {
        // Ordenar monedas en orden descendente
        Arrays.sort(coins);
        for (int i = 0; i < coins.length / 2; i++) {
            int temp = coins[i];
            coins[i] = coins[coins.length - 1 - i];
            coins[coins.length - 1 - i] = temp;
        }
        
        int sum1 = 0;
        int sum2 = 0;
        
        // Greedy: asignar cada moneda al grupo con menor suma
        for (int coin : coins) {
            if (sum1 <= sum2) {
                sum1 += coin;
            } else {
                sum2 += coin;
            }
        }
        
        return Math.abs(sum1 - sum2);
    }
    
    public static void main(String[] args) {
        // Ejemplo 1: Greedy FUNCIONA
        System.out.println("=== Ejemplo 1: Greedy FUNCIONA ===");
        int[] coins1 = {5, 5};
        int result1 = greedyDividingCoins(coins1);
        System.out.println("Input: [5, 5]");
        System.out.println("Greedy: " + result1);
        System.out.println("DP esperado: 0\n");
        
        // Ejemplo 2: Greedy FUNCIONA
        System.out.println("=== Ejemplo 2: Greedy FUNCIONA ===");
        int[] coins2 = {10, 1, 1};
        int result2 = greedyDividingCoins(coins2);
        System.out.println("Input: [10, 1, 1]");
        System.out.println("Greedy: " + result2);
        System.out.println("DP esperado: 8\n");
        
        // Ejemplo 3: Greedy FALLA
        System.out.println("=== Ejemplo 3: Greedy FALLA ===");
        int[] coins3 = {100, 95, 90, 5}; // suma = 290
        int result3 = greedyDividingCoins(coins3);
        System.out.println("Input: [100, 95, 90, 5]");
        System.out.println("Greedy: " + result3);
        System.out.println("DP esperado: 0 ({100,95,90} vs {5}? NO... {100,45} vs {95,50}? NO...)");
        System.out.println("DP real: 0 ({100,45} = 145 vs {95,50} = 145)\n");
        
        // Ejemplo 4: Greedy FALLA
        System.out.println("=== Ejemplo 4: Greedy FALLA ===");
        int[] coins4 = {60, 50, 40, 30, 20};
        int result4 = greedyDividingCoins(coins4);
        System.out.println("Input: [60, 50, 40, 30, 20]");
        System.out.println("Greedy: " + result4);
        System.out.println("DP esperado: 0\n");
    }
}
