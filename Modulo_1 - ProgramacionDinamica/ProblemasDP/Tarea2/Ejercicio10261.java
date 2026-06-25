import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio10261 {

    public static void solveFerryLoading(int ferryLength, List<Integer> cars) {
        int capacity = ferryLength * 100;
        int n = cars.size();
        
        // dp[i][p][s] = true si podemos cargar i autos con p cm en port y s cm en starboard
        boolean[][][] dp = new boolean[n + 1][capacity + 1][capacity + 1];
        char[][][] choice = new char[n + 1][capacity + 1][capacity + 1];
        
        dp[0][0][0] = true;
        
        int maxCars = 0;
        int bestPort = 0, bestStarboard = 0;
        
        for (int i = 0; i < n; i++) {
            int carLen = cars.get(i);
            
            for (int p = 0; p <= capacity; p++) {
                for (int s = 0; s <= capacity; s++) {
                    if (!dp[i][p][s]) continue;
                    
                    // Opción 1: No cargar este auto
                    if (!dp[i + 1][p][s]) {
                        dp[i + 1][p][s] = true;
                        choice[i + 1][p][s] = 'n';
                    }
                    
                    // Opción 2: Cargar en port
                    if (p + carLen <= capacity && !dp[i + 1][p + carLen][s]) {
                        dp[i + 1][p + carLen][s] = true;
                        choice[i + 1][p + carLen][s] = 'p';
                        if (i + 1 > maxCars) {
                            maxCars = i + 1;
                            bestPort = p + carLen;
                            bestStarboard = s;
                        }
                    }
                    
                    // Opción 3: Cargar en starboard
                    if (s + carLen <= capacity && !dp[i + 1][p][s + carLen]) {
                        dp[i + 1][p][s + carLen] = true;
                        choice[i + 1][p][s + carLen] = 's';
                        if (i + 1 > maxCars) {
                            maxCars = i + 1;
                            bestPort = p;
                            bestStarboard = s + carLen;
                        }
                    }
                }
            }
        }
        
        // Reconstruir solución
        List<String> solution = new ArrayList<>();
        int p = bestPort, s = bestStarboard;
        
        for (int i = maxCars; i > 0; i--) {
            char c = choice[i][p][s];
            if (c == 'p') {
                solution.add(0, "port");
                p -= cars.get(i - 1);
            } else if (c == 's') {
                solution.add(0, "starboard");
                s -= cars.get(i - 1);
            }
        }
        
        System.out.println(maxCars);
        for (String side : solution) {
            System.out.println(side);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        for (int caseNum = 0; caseNum < t; caseNum++) {
            if (caseNum > 0) System.out.println();
            
            int ferryLength = sc.nextInt();
            List<Integer> cars = new ArrayList<>();
            
            while (true) {
                int carLen = sc.nextInt();
                if (carLen == 0) break;
                cars.add(carLen);
            }
            
            solveFerryLoading(ferryLength, cars);
        }
        sc.close();
    }

}
