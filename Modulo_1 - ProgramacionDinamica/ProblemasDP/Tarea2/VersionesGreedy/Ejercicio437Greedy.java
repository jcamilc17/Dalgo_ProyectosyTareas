import java.util.ArrayList;
import java.util.List;

public class Ejercicio437Greedy {

    static class Block {
        int length, width, height;
        
        public Block(int l, int w, int h) {
            if (l < w) { int temp = l; l = w; w = temp; }
            this.length = l;
            this.width = w;
            this.height = h;
        }
        
        public int baseArea() { return length * width; }
        
        public boolean canPlaceOn(Block other) {
            return this.length < other.length && this.width < other.width;
        }
    }
    
    public static int greedyTower(int[][] blockDimensions) {
        List<Block> allBlocks = new ArrayList<>();
        
        // Generar todas las rotaciones
        for (int[] dims : blockDimensions) {
            allBlocks.add(new Block(dims[0], dims[1], dims[2]));
            allBlocks.add(new Block(dims[0], dims[2], dims[1]));
            allBlocks.add(new Block(dims[1], dims[2], dims[0]));
        }
        
        // Ordenar por area de base descendente
        allBlocks.sort((a, b) -> Integer.compare(b.baseArea(), a.baseArea()));
        
        int height = 0;
        Block lastBlock = null;
        
        // Greedy: tomar bloques en orden si caben
        for (Block block : allBlocks) {
            if (lastBlock == null || block.canPlaceOn(lastBlock)) {
                height += block.height;
                lastBlock = block;
            }
        }
        
        return height;
    }

    

    public static void main(String[] args) {
        // Ejemplo 1: Un solo bloque cúbico
        System.out.println("=== Ejemplo 1: Bloque cúbico ===");
        int[][] blocks1 = {{10, 10, 10}};
        int result1 = greedyTower(blocks1);
        System.out.println("Greedy: " + result1);
        System.out.println("DP esperado: 10\n");
        
        // Ejemplo 2: Dos bloques donde Greedy FALLA
        System.out.println("=== Ejemplo 2: Greedy FALLA ===");
        int[][] blocks2 = {{11, 8, 6}, {9, 7, 1}};
        int result2 = greedyTower(blocks2);
        System.out.println("Greedy: " + result2);
        System.out.println("DP esperado: 20\n");
        
        // Ejemplo 3: Del PDF - caso 2
        System.out.println("=== Ejemplo 3: Del PDF ===");
        int[][] blocks3 = {{6, 8, 10}, {5, 5, 5}};
        int result3 = greedyTower(blocks3);
        System.out.println("Greedy: " + result3);
        System.out.println("DP esperado: 21\n");
        
        // Ejemplo 4: Caso simple donde funciona
        System.out.println("=== Ejemplo 4: Greedy funciona ===");
        int[][] blocks4 = {{5, 5, 5}};
        int result4 = greedyTower(blocks4);
        System.out.println("Greedy: " + result4);
        System.out.println("DP esperado: 5\n");
    }

}
