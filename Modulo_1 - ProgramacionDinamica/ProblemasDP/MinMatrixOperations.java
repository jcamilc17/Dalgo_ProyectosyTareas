import java.util.Arrays;

public class MinMatrixOperations {
    public static long minNumOperations(long[] dimArray, long[][] memo, int i, int j) {
        if (i == j) {
            return 0;
        }
        if (memo[i][j] >= 0) {
            return memo[i][j];
        }

        long cost = Long.MAX_VALUE / 2;

        for (int k = i; k < j; k++) {
            long multLeft  = minNumOperations(dimArray, memo, i, k);
            long multRight = minNumOperations(dimArray, memo, k + 1, j);
            long multO     = dimArray[i - 1] * dimArray[k] * dimArray[j];
            long c = multLeft + multRight + multO;
            if (c < cost) {
                cost = c;
            }
        }

        memo[i][j] = cost;
        return cost;
    }

    public static void printMemo(long[][] memo, int n) {
        System.out.println("\nTabla de memoización:");
        System.out.print("     ");
        for (int j = 1; j < n; j++) {
            System.out.printf("%6d", j);
        }
        System.out.println();

        for (int i = 1; i < n; i++) {
            System.out.printf("%4d:", i);
            for (int j = 1; j < n; j++) {
                if (memo[i][j] < 0) {
                    System.out.printf("%6s", "-");
                } else {
                    System.out.printf("%6d", memo[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        long[] matrixDimArray = {2, 8, 2, 5, 5, 10, 6, 5};
        int n = matrixDimArray.length;

        long[][] memo = new long[n][n];
        for (long[] row : memo)
            Arrays.fill(row, -1L);

        long result = minNumOperations(matrixDimArray, memo, 1, n - 1);
        System.out.println("Minimum number of operations: " + result);

        printMemo(memo, n);
    }
}