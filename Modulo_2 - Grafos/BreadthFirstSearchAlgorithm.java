import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BreadthFirstSearchAlgorithm {

    public static void breadthFirstSearch(List<List<Integer>> graph, boolean[] visited, int startVertex) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(startVertex); // Agrego Vertice Inicial a la cola
        visited[startVertex] = true; // Agrego Vertice Inicial a Lista de Visitados

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visitando: " + current);

            // Revisar todos los vecinos de current
            for (int neighbor : graph.get(current)) {

                // Si no fue visitado, lo agrego
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    public static int minMidEdgesBfs(List<List<Integer>> graph , int startVertex, int targetVertex) {
        boolean[] visited = new boolean[graph.size()];
        int[] distance = new int[graph.size()];

        Queue<Integer> queue = new LinkedList<>();
        queue.add(startVertex); // Agrego Vertice Inicial a la cola
        visited[startVertex] = true; // Agrego Vertice Inicial a Lista de Visitados
        distance[startVertex] = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visitando: " + current);
            if (current == targetVertex) {
                return distance[current];
            }
            // Revisar todos los vecinos de current
            for (int neighbor : graph.get(current)) {
                // Si no fue visitado, lo agrego
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1;
                    queue.add(neighbor);
                }
            }
        }
        return -1; // Si no se encuentra el targetVertex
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

        System.out.println("BFS desde vértice 0:");
        breadthFirstSearch(graph, visited, 0);

        int minDist = minMidEdgesBfs(graph,0, 7);
        System.out.println("Cantidad minima de aristas intermedias entre el nodo 0 y el 7: "+ minDist);
    }

}
