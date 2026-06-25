public class FloydWarshalAlgorithm {

    static final int INF = Integer.MAX_VALUE/2;

    public static int floydWarshal(int[][] graph, int iVertex, int jVertex, int kV) {
        int V = graph.length;
        int[][][] dp = new int[V + 1][V][V];

        // Caso base
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                dp[0][i][j] = graph[i][j];

        // Llenar la tabla
        for (int k = 1; k <= V; k++)
            for (int i = 0; i < V; i++)
                for (int j = 0; j < V; j++) {
                    int sinIntermedio = dp[k-1][i][j];
                    int conIntermedio = dp[k-1][i][k-1] + dp[k-1][k-1][j];
                    dp[k][i][j] = Math.min(sinIntermedio, conIntermedio);
                }

        return dp[kV][iVertex][jVertex]; 
    }

    public static int floydWarshal2(int[][] graph, int iV, int jV, int maxK) {
        int n = graph.length;
        int[][] dist = new int[n][n];
        // Inicialización correcta
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                dist[i][j] = graph[i][j];

        for (int k = 0; k < maxK; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                   if (dist[i][k] != Integer.MAX_VALUE/2 && dist[k][j] != Integer.MAX_VALUE/2) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }
        return dist[iV][jV];
    }

    public static void main(String[] args) {
        int INF = FloydWarshalAlgorithm.INF;

        int[][] adyMatrix = {
            {  0,  9, INF,  3,  5, INF},
            {  9,  0,   2, INF, INF,  4},
            {INF,  2,   0,  3, INF,  4},
            {  3, INF,  3,  0,  8,  9},
            {  5, INF, INF,  8,  0,  6},
            {INF,  4,   4,  9,  6,  0}
        };

        int iVertex = 3;
        int jVertex = 5;
        int kVertexes = 2;
        int result = floydWarshal(adyMatrix, iVertex - 1, jVertex - 1, kVertexes); // todos los intermedios
        System.out.println("Costo mínimo del vértice 3 al 5 visitando por maximo "+kVertexes +" vértices intermedios: " + result);

        // Distancia más corta del nodo 0 al nodo 3
        int resultado2 = floydWarshal2(adyMatrix, 2, 4, 2);

        if (resultado2 == Integer.MAX_VALUE) {
            System.out.println("No hay camino entre los nodos");
        } else {
            System.out.println("Distancia más corta: " + resultado2); // → 6
        }
    }
}