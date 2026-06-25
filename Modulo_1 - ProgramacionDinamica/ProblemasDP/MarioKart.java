public class MarioKart {

    public static double chanceOfWinning(int n, double p) {
        double q = 1 - p; // Probabilidad de que gane B
        // dp[i][j] = P'(i, j)
        // i = total carreras jugadas consideradas (hasta 2n)
        // j = carreras que B aún necesita ganar (hasta n)
        double[][] dp = new double[2 * n + 1][n + 1];
        for (int i = 0; i <= 2*n; i++) {
            for (int j = 0; j <= Math.min(i, n); j++) {
                if (j == i) {
                    dp[i][j] = 1.0; // Gana A (nadie necesita más)
                } else if (j == 0) {
                    dp[i][j] = 0.0; // Gana B (B ya ganó n carreras)
                } else {
                    dp[i][j] = p * dp[i - 1][j] + q * dp[i - 1][j - 1];
                }
            }
        }
        return dp[2 * n][n];
    }

    public static void main(String[] args) {
        double p = 0.6; // Probabilidad de que A gane una carrera
        for (int n = 1; n <= 8; n++) { 
            System.out.printf("n=%d → P'(2n,n) = %.8f%n", n, chanceOfWinning(n, p));
        }
    }
}
