import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio166 {

    static int[] coinValues = {5, 10, 20, 50, 100, 200}; // valores en centavos

    /**
     * Funcion para el num minimo de monedas para hacer un pago con las
     * monedas disponibles. Se itera sobre posibles montos de pago desde
     * el monto de la transaccion hasta el total disponible.
     * Retorna el num minimo de monedas necesarias para pagar y devolver el cambio.
     */
    public static int makeChange(int[] availableCoins, int amount) {
        if (amount == 0) { // si el monto es 0, no se necesitan monedas
            return 0;
        }
        int [] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        // iterar i sobre cada tipo de moneda disponible
        for (int i = 0; i < availableCoins.length; i++) {
            int coinValue = coinValues[i]; // 
            int maxCoins = availableCoins[i]; 
            // iterar j desde el valor de la moneda hasta el monto total
            for (int j = amount; j >= coinValue; j--) { 
                // iterar k desde 1 hasta el número máximo de monedas disponibles para esa denominación
                // Y también asegurarse de que k * coinValue no exceda j
                for (int k = 1; k <= maxCoins && k * coinValue <= j; k++) {
                    // Si es posible hacer el cambio para j - k * coinValue, entonces actualizar dp[j]
                    if (dp[j - k * coinValue] != Integer.MAX_VALUE) { 
                        // min(dp[j], dp[j - k * coinValue] + k) porque estamos usando k monedas de esta denominación
                        dp[j] = Math.min(dp[j], dp[j - k * coinValue] + k);
                    }
                }
                
            }
        }
        if (dp[amount] == Integer.MAX_VALUE) {
            return -1; // no es posible hacer el cambio con las monedas disponibles
        } else {
            return dp[amount];
        }
    }

    /**
     * Calcula el número mínimo de monedas necesarias para componer
     * una cantidad dada (en centavos) utilizando un número ilimitado
     * de monedas definidas en {@code coinValues}.
     *
     * Usa programación dinámica donde {@code dp[i]} representa el
     * mínimo número de monedas para obtener el importe {@code i}.
     * Retorna {@code dp[amount]}. Si {@code amount == 0}, retorna 0.
     *
     * @param amount importe deseado en centavos (>= 0)
     * @return número mínimo de monedas que suman exactamente
     *         {@code amount}, o {@code Integer.MAX_VALUE} si no es posible
     */
    public static int minCoinsChange(int amount) {
        if (amount == 0) { // si el monto es 0, no se necesitan monedas
            return 0;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        // iterar i desde 1 hasta el monto total
        for (int i = 1; i <= amount; i++) {
            // iterar sobre cada tipo de moneda disponible
            for (int coin : coinValues) {
                // Si el valor de la moneda es menor o igual a i, y si es posible hacer el cambio para i - coin, entonces actualizar dp[i]
                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount];
    }

    public static int solveMin(int[] available, int amountCents) {
        int minCoins = Integer.MAX_VALUE; // inicialmente, el número mínimo de monedas es infinito
        
        int totalAvailable = 0; // calcular el total disponible en centavos
        for (int i = 0; i < available.length; i++) {
            totalAvailable += available[i] * coinValues[i]; // sumamos el valor total de las monedas disponibles
        }
        
        for (int payment = amountCents; payment <= totalAvailable; payment++) {
            int coinsUsed = makeChange(available, payment); // calcular el número de monedas necesarias para hacer el pago con el monto actual
            
            if (coinsUsed != -1) { // si es posible hacer el pago con las monedas disponibles
                int change = payment - amountCents; // calcular el cambio que se debe devolver
                int changeCoins = minCoinsChange(change); // calcular el número mínimo de monedas para devolver el cambio
                minCoins = Math.min(minCoins, coinsUsed + changeCoins); // actualizar el número mínimo de monedas si es menor que el actual
            }
        }
        
        return minCoins;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            int[] available = new int[6];
            
            // Leer las 6 cantidades de monedas
            for (int i = 0; i < 6; i++) {
                available[i] = sc.nextInt();
            }
            
            // Verificar condición de terminación (0 0 0 0 0 0)
            if (available[0] == 0 && available[1] == 0 && available[2] == 0 &&
                available[3] == 0 && available[4] == 0 && available[5] == 0) {
                break;
            }
            
            // Leer el monto de la transacción
            double price = sc.nextDouble();
            int amountCents = (int) Math.round(price * 100);
            
            // Resolver y mostrar resultado
            int result = solveMin(available, amountCents);
            System.out.printf("%3d\n", result);
        }
        
        sc.close();
    }
}


