public class Ejercicio166Greedy {

    static int[] coinValues = {5, 10, 20, 50, 100, 200}; // valores en centavos
    
    public static int greedyMakingChange(int[] available, int amountCents) {
        int[] coinsUsed = new int[6];
        int remaining = amountCents;
        int totalCoins = 0;
        
        // Greedy: usar monedas de mayor valor primero
        for (int i = available.length - 1; i >= 0; i--) {
            while (available[i] > 0 && remaining >= coinValues[i]) {
                remaining -= coinValues[i];
                coinsUsed[i]++;
                totalCoins++;
            }
        }
        
        // Si no podemos pagar exacto, el greedy falla
        if (remaining != 0) {
            return -1; // no se puede pagar exacto
        }
        
        // No considera cambio, solo pago exacto
        return totalCoins;
    }
    
    public static void main(String[] args) {
        // Ejemplo 1: Greedy FUNCIONA - Caso óptimo
        System.out.println("=== Ejemplo 1: Greedy FUNCIONA ===");
        int[] available1 = {1, 0, 0, 0, 1, 0}; // 1×5c, 1×$1
        int amount1 = 105;
        int result1 = greedyMakingChange(available1, amount1);
        if (result1 != -1) {
            System.out.println("Greedy: " + result1 + " monedas (pago exacto)");
        } else {
            System.out.println("Greedy: No puede pagar exacto");
        }
        System.out.println("DP esperado: 2 monedas\n");
        
        // Ejemplo 2: Greedy FUNCIONA - Otro caso óptimo
        System.out.println("=== Ejemplo 2: Greedy FUNCIONA ===");
        int[] available2 = {0, 1, 0, 0, 1, 0}; // 1×10c, 1×$1
        int amount2 = 110;
        int result2 = greedyMakingChange(available2, amount2);
        if (result2 != -1) {
            System.out.println("Greedy: " + result2 + " monedas (pago exacto)");
        } else {
            System.out.println("Greedy: No puede pagar exacto");
        }
        System.out.println("DP esperado: 2 monedas\n");
        
        // Ejemplo 3: Greedy FALLA - No considera pagar de más
        System.out.println("=== Ejemplo 3: Greedy FALLA ===");
        int[] available3 = {2, 4, 2, 0, 1, 0}; // 2×5c, 4×10c, 2×20c, 0×50c, 1×$1
        int amount3 = 55;
        int result3 = greedyMakingChange(available3, amount3);
        if (result3 != -1) {
            System.out.println("Greedy: " + result3 + " monedas (pago exacto)");
        } else {
            System.out.println("Greedy: No puede pagar exacto");
        }
        System.out.println("DP esperado: 3 monedas (paga $1.05, recibe 50c)\n");
        
        // Ejemplo 4: Greedy FALLA - No puede pagar exacto
        System.out.println("=== Ejemplo 4: Greedy FALLA completamente ===");
        int[] available4 = {0, 2, 0, 1, 1, 0}; // 2×10c, 1×50c, 1×$1
        int amount4 = 65;
        int result4 = greedyMakingChange(available4, amount4);
        if (result4 != -1) {
            System.out.println("Greedy: " + result4 + " monedas (pago exacto)");
        } else {
            System.out.println("Greedy: No puede pagar exacto");
        }
        System.out.println("DP esperado: 5 monedas (paga $1.10, recibe 45c)\n");
    }

}
