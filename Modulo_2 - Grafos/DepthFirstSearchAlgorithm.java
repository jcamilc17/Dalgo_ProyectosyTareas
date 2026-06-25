import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class DepthFirstSearchAlgorithm {

    public static void depthFirstSearch(List<List<Integer>> graph, boolean[] visited, int startVertex) {
        Stack<Integer> stack = new Stack<>();
        stack.push(startVertex);
        visited[startVertex] = true;
        while (!stack.isEmpty()) {
            int current = stack.pop();
            System.out.println("Visitando: " + current);

            // Revisar todos los vecinos de current
            for (int neighbor : graph.get(current)) {

                // Si no fue visitado, lo agrego
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }
    }

    public static int dfsMiddleVertexes(List<List<Integer>> graph, boolean[] visited, int startVertex, int endVertex) {
        Stack<Integer> stack = new Stack<>();
        stack.push(startVertex);
        visited[startVertex] = true;
        int midVertexCount = 0;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            System.out.println("Visitando: " + current);
            if (current == endVertex) {
                break;
            }

            // Ordenar vecinos de MAYOR a MENOR para que el menor salga primero del stack
            List<Integer> neighbors = new ArrayList<>(graph.get(current));
            neighbors.sort(Collections.reverseOrder());

            for (int neighbor : neighbors) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                    if (neighbor != endVertex) {
                        midVertexCount++;
                    }
                }
            }
        }
        return midVertexCount;
    }


    public static void main(String[] args) {
        int V = 10; // Número de vértices

        // Crear lista de adyacencia
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        // Agregar aristas (bidireccionales)
        graph.get(0).add(2); graph.get(2).add(0);
        graph.get(0).add(3); graph.get(3).add(0);
        graph.get(0).add(5); graph.get(5).add(0);

        graph.get(1).add(3); graph.get(3).add(1);
        graph.get(1).add(4); graph.get(4).add(1);
        graph.get(1).add(6); graph.get(6).add(1);

        graph.get(2).add(4); graph.get(4).add(2);
        graph.get(2).add(7); graph.get(7).add(2);

        graph.get(3).add(8); graph.get(8).add(3);

        graph.get(4).add(9); graph.get(9).add(4);

        graph.get(5).add(6); graph.get(6).add(5);
        graph.get(5).add(9); graph.get(9).add(5);

        graph.get(6).add(7); graph.get(7).add(6);

        graph.get(7).add(8); graph.get(8).add(7);

        graph.get(8).add(9); graph.get(9).add(8);
        
        boolean[] visited = new boolean[V];

        System.out.println("DFS desde vértice 0:");
        depthFirstSearch(graph, visited, 0);

        boolean[] visited2 = new boolean[graph.size()];
        System.out.println("Numero de Vertices Intermedios entre 0 y 3 usando DFS: "+ dfsMiddleVertexes(graph, visited2, 0, 3));
    }
}
