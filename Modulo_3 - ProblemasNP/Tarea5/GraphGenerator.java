import java.io.*;
import java.util.Random;

public class GraphGenerator {

    public static void main(String[] args) throws IOException {
        // Crear carpetas
        new File("random").mkdirs();
        new File("dense").mkdirs();
        new File("sparse").mkdirs();
        new File("star").mkdirs();
        new File("bipartite").mkdirs();

        int[] sizes = {100, 1000, 10000};

        for (int n : sizes) {
            generateRandom(n, n * 3, 1);
            generateDense(n, 1);
            generateSparse(n, 1);
            generateStar(n, 1);
            generateBipartite(n, 1);
        }
    }

    public static void generateRandom(int numNodes, int numEdges, int algoritmo) throws IOException {
        Random rand = new Random();
        PrintWriter pw = new PrintWriter(new FileWriter("random/random_" + numNodes + ".txt"));
        pw.println(algoritmo);

        for (int i = 0; i < numEdges; i++) {
            int from = rand.nextInt(numNodes) + 1;
            int to   = rand.nextInt(numNodes) + 1;
            if (from != to) {
                pw.println(from + "\t" + to);
            }
        }
        pw.close();
        System.out.println("Generado: random/random_" + numNodes + ".txt");
    }

    public static void generateDense(int numNodes, int algoritmo) throws IOException {
        int k = 10;
        PrintWriter pw = new PrintWriter(new FileWriter("dense/dense_" + numNodes + ".txt"));
        pw.println(algoritmo);

        for (int i = 1; i <= numNodes; i++) {
            for (int j = 1; j <= k; j++) {
                int neighbor = (i + j) % numNodes + 1;
                if (i != neighbor) {
                    pw.println(i + "\t" + neighbor);
                }
            }
        }
        pw.close();
        System.out.println("Generado: dense/dense_" + numNodes + ".txt");
    }

    public static void generateSparse(int numNodes, int algoritmo) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("sparse/sparse_" + numNodes + ".txt"));
        pw.println(algoritmo);

        for (int i = 1; i < numNodes; i++) {
            pw.println(i + "\t" + (i + 1));
        }
        pw.close();
        System.out.println("Generado: sparse/sparse_" + numNodes + ".txt");
    }

    public static void generateStar(int numNodes, int algoritmo) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("star/star_" + numNodes + ".txt"));
        pw.println(algoritmo);

        for (int i = 2; i <= numNodes; i++) {
            pw.println(1 + "\t" + i);
        }
        pw.close();
        System.out.println("Generado: star/star_" + numNodes + ".txt");
    }

    public static void generateBipartite(int numNodes, int algoritmo) throws IOException {
        Random rand = new Random();
        int half = numNodes / 2;
        PrintWriter pw = new PrintWriter(new FileWriter("bipartite/bipartite_" + numNodes + ".txt"));
        pw.println(algoritmo);

        for (int i = 1; i <= half; i++) {
            for (int j = 0; j < 3; j++) {
                int neighbor = half + rand.nextInt(half) + 1;
                pw.println(i + "\t" + neighbor);
            }
        }
        pw.close();
        System.out.println("Generado: bipartite/bipartite_" + numNodes + ".txt");
    }
}