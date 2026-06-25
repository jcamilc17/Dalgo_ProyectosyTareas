public class RodCuttingProblem {

    public static int rodCuttingTopDown(int[] prices, int n) {
        int[] revenue = new int[n+1]; // r[0..n]
        for (int i = 0; i <= n; i++){
            revenue[i] = Integer.MIN_VALUE; // r[i] = -inf
        }
        revenue[0] = 0; // Caso Base: r[0] = 0
        return rodCuttingAux(prices, n, revenue);
    }

    public static int rodCuttingAux(int[] prices, int n, int[] r) {
        if (r[n] >= 0) { 
            return r[n];
        }
        int q = Integer.MIN_VALUE; // r[n] = -inf
        for (int i = 1; i <= n; i++) {
            int restanteBarra = n - i; // Sacamos el resto de la barra despues de cortar
            q = Math.max(q, prices[i-1] + rodCuttingAux(prices, restanteBarra, r)); // q = max(q, p[i] + r[n - i])
        }
        
        r[n] = q;
        return q;
    }
        

    public static void main(String[] args) {
        int[] prices = {1, 5, 8, 9, 10, 17, 17, 20, 24, 30};
        int n = 8;
        int maxRevenue = rodCuttingTopDown(prices, n);
        System.out.println("Maximum Revenue for rod of length " + n + " is: " + maxRevenue);
    }
}
