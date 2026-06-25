import java.util.Scanner;

public class Ejercicio562 {
    // Función para encontrar la mínima diferencia entre dos subconjuntos de monedas
    public static int minDifference(int[] coins) {
        int totalSum = 0;
        for (int coin : coins) { // Calcular la suma total de las monedas
            totalSum += coin;
        }
        
        // El objetivo es encontrar un subconjunto de monedas cuya suma sea lo más cercana posible a totalSum / 2
        int target = totalSum / 2;
        
        // dp[i] = true si podemos formar la suma i
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; // siempre podemos formar 0 (no tomando ninguna moneda)
        
        // Para cada moneda
        for (int coin : coins) {
            // Recorrer de atrás para adelante para evitar usar la misma moneda dos veces
            for (int j = target; j >= coin; j--) {
                if (dp[j - coin]) {
                    dp[j] = true;
                }
            }
        }
        
        // Encontrar la máxima suma <= target que podemos formar
        int maxSum = 0;
        for (int i = target; i >= 0; i--) {
            if (dp[i]) {
                maxSum = i;
                break;
            }
        }
        
        // Persona 1: maxSum
        // Persona 2: totalSum - maxSum
        // Diferencia: (totalSum - maxSum) - maxSum = totalSum - 2*maxSum
        return totalSum - 2 * maxSum;
    }
    
    public static int solveDividingCoins(int m, int[] coins) {
        return minDifference(coins);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt(); // número de casos de prueba
        
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt(); // número de monedas
            int[] coins = new int[m];
            
            for (int j = 0; j < m; j++) {
                coins[j] = sc.nextInt();
            }
            
            int result = solveDividingCoins(m, coins);
            System.out.println(result);
        }
        
        sc.close();
    }

}
