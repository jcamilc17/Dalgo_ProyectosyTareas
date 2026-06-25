import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class VertexCover {

    public static class Graph {

        // Nodos del grafo
        private Set<Integer> nodes;

        // Aristas del Grafo
        private List<Edge> edges;

        // Clase interna para representar una arista
        public static class Edge {
            private int from;
            private int to;

            public Edge(int from, int to) {
                this.from = from;
                this.to = to;
            }
            // Get nodo origen
            public int getFrom() {
                return from;
            }
            // Get nodo destino
            public int getTo() {
                return to;
            }
        }

        public Graph(Set<Integer> nodes, List<Edge> edges) {
            this.nodes = nodes;
            this.edges = edges;
        }

        // Get nodos del grafo
        public Set<Integer> getNodes() {
            return nodes;
        }

        // Get aristas del grafo
        public List<Edge> getEdges() {
            return edges;
        }

        // Verifica si el conjunto de nodos cubre todas las aristas
        public boolean isCovered(Set<Integer> cover) {
            List<Edge> remaining = new ArrayList<>(edges);
            // Elimina si alguna de las aristas es cubierta por el conjunto de nodos
            remaining.removeIf(e -> cover.contains(e.getFrom()) || cover.contains(e.getTo()));
            return remaining.isEmpty();
        }

        // Elimina las aristas que están conectadas a un nodo específico
        public List<Edge> removeEdgesWithNode(List<Edge> edges, int node) {
            List<Edge> remaining = new ArrayList<>(edges);
            remaining.removeIf(e -> e.getFrom() == node || e.getTo() == node);
            return remaining;
        }

        // Encuentra el nodo con el mayor grado (más aristas conectadas)
        public int maxDegreeNode(List<Edge> edges) {
            Map<Integer, Integer> degree = new HashMap<>();
            for (Edge e : edges) {
                degree.merge(e.getFrom(), 1, Integer::sum);
                degree.merge(e.getTo(),   1, Integer::sum);
            }
            return Collections.max(degree.entrySet(), Map.Entry.comparingByValue()).getKey();
        }
        
    }

    // Algoritmo 1: Aproximación Cover
    public static Set<Integer> approxCover(Graph graph) {
        Set<Integer> cover = new HashSet<>();
        Set<Integer> nodes = graph.getNodes();
        List<Graph.Edge> edges = new ArrayList<>(graph.getEdges());

        while (!edges.isEmpty()) {
            Graph.Edge edge = edges.get(0);
            int from = edge.getFrom();
            int to = edge.getTo();
            cover.add(from);
            cover.add(to);
            edges = graph.removeEdgesWithNode(edges, to);
            edges = graph.removeEdgesWithNode(edges, from);
        }
        return cover;
    }

    // Algoritmo 2: Greedy Cover
    public static Set<Integer> greedyCover(Graph graph) {
        Set<Integer> cover = new HashSet<>();
        List<Graph.Edge> edges = new ArrayList<>(graph.getEdges());

        while (!edges.isEmpty()) {
            int maxNode = graph.maxDegreeNode(edges);
            cover.add(maxNode);
            edges = graph.removeEdgesWithNode(edges, maxNode);
        }
        return cover;
    }

    // Algoritmo 3: Monte Carlo Iterativo Mejor de 20 Iteraciones
    public static Set<Integer> monteCarloCover(Graph graph) {
        Set<Integer> best = null;
        Random rand = new Random();

        for (int i = 0; i < 20; i++) {
            Set<Integer> cover = new HashSet<>();
            List<Graph.Edge> edges = new ArrayList<>(graph.getEdges());

            while (!edges.isEmpty()) {
                Graph.Edge edge = edges.get(0);
                int node = rand.nextBoolean() ? edge.getFrom() : edge.getTo();
                cover.add(node);
                edges = graph.removeEdgesWithNode(edges, node);
            }

            if (best == null || cover.size() < best.size()) {
                best = cover;
            }
        }
        return best;
    }

    // Algoritmo 4: Backtracking Exacto
    public static Set<Integer> exactCover(Graph graph) {
        Set<Integer> approx = approxCover(graph);
        Set<Integer> greedy = greedyCover(graph);

        Set<Integer> best;
        if (approx.size() <= greedy.size()) {
            best = new HashSet<>(approx);
        } else {
            best = new HashSet<>(greedy);
        }

        List<Integer> nodeList = new ArrayList<>(graph.getNodes());
        backtrack(graph, nodeList, 0, new HashSet<>(), best);
        return best;
    }

    private static void backtrack(Graph graph, List<Integer> nodeList, int index,
                               Set<Integer> current, Set<Integer> best) {
        // Caso Base: Cubre todas las aristas -> actualizar mejor solución                        
        if (graph.isCovered(current)) {
            if (current.size() < best.size()) {
                best.clear();
                best.addAll(current);
            }
            return;
        }
        // Poda: Si |current| >= |best|, no tiene sentido seguir explorando
        if (current.size() >= best.size()) {
            return;
        }
        // Poda: Si ya exploramos todos los nodos, no hay más opciones
        if (index >= nodeList.size()) {
            return;
        }
        // Elegir el nodo actual
        int node = nodeList.get(index);
        // Rama 1: incluir el nodo
        current.add(node);
        backtrack(graph, nodeList, index + 1, current, best);
        current.remove(node);
        // Rama 2: no incluir el nodo
        backtrack(graph, nodeList, index + 1, current, best);
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Uso: java VertexCover <archivo> <algoritmo>");
            System.out.println("Algoritmos disponibles: approxCover | greedyCover | montecarloCover | exactCover");
            return;
        }
 
        String inputFile  = args[0];
        String algoritmo  = args[1];
        String outputFile = inputFile.replace(".txt", "_out.txt");
 
        // Leer archivo de entrada (solo aristas, sin numero de algoritmo)
        Set<Integer>      nodes = new HashSet<>();
        List<Graph.Edge>  edges = new ArrayList<>();
 
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.trim().split("[ \t]+");
            int from = Integer.parseInt(parts[0]);
            int to   = Integer.parseInt(parts[1]);
            nodes.add(from);
            nodes.add(to);
            edges.add(new Graph.Edge(from, to));
        }
        br.close();
 
        Graph graph = new Graph(nodes, edges);
 
        // Ejecutar el algoritmo indicado
        long start = System.currentTimeMillis();
 
        Set<Integer> cover;
        switch (algoritmo) {
            case "approxCover"      -> cover = approxCover(graph);
            case "greedyCover"      -> cover = greedyCover(graph);
            case "montecarloCover"  -> cover = monteCarloCover(graph);
            case "exactCover"       -> cover = exactCover(graph);
            default -> {
                System.out.println("Algoritmo desconocido: " + algoritmo);
                System.out.println("Opciones: approxCover | greedyCover | montecarloCover | exactCover");
                return;
            }
        }
 
        long end = System.currentTimeMillis();
 
        // Escribir salida
        PrintWriter pw = new PrintWriter(new FileWriter(outputFile));
        pw.println("Vertices: " + cover);
        pw.println("Tamanio: " + cover.size());
        pw.println("Tiempo: " + (end - start) + " ms");
        pw.close();
 
    }
}
