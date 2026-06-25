import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio437 {

    static class Block { // Clase para representar cada bloque con sus dimensiones
        int length, width, height;
        public Block(int l, int w, int h) {
        if (l < w) { // Asegurarse de que length sea el lado más largo y width el más corto
                int temp = l;
                l = w;
                w = temp;
            }
            this.length = l;
            this.width = w;
            this.height = h;
        }
        public int baseArea() { // Retorna el área de la base del bloque
            return length * width;
        }
        public boolean canPlaceOn(Block other) {
            // Este bloque puede ir encima de 'other' si ambas dimensiones de base son estrictamente menores
            return this.length < other.length && this.width < other.width;
        }
    }

    // Método para generar todas las rotaciones posibles de un bloque dado sus dimensiones
    public static List<Block> generateAllRotations(int x, int y, int z) {
        List<Block> blocks = new ArrayList<>();
        
        // 3 posibles rotaciones (cada dimensión puede ser altura)
        blocks.add(new Block(x, y, z)); // z es altura
        blocks.add(new Block(x, z, y)); // y es altura
        blocks.add(new Block(y, z, x)); // x es altura
        
        return blocks;
    }

    // Método para calcular la altura máxima de la torre usando programación dinámica
    public static int maxTowerHeight(List<Block> blocks) {
        // Ordenar por área de base descendente
        blocks.sort((a, b) -> Integer.compare(b.baseArea(), a.baseArea()));
        
        int n = blocks.size();
        int[] dp = new int[n];
        
        // dp[i] = altura máxima de torre terminando en bloque i
        for (int i = 0; i < n; i++) {
            dp[i] = blocks.get(i).height;
            // Verificar bloques anteriores para ver si podemos colocar el bloque i encima de alguno de ellos
            for (int j = 0; j < i; j++) {
                // Si el bloque i puede colocarse sobre el bloque j, entonces actualizar dp[i] si es mayor que la altura actual
                if (blocks.get(i).canPlaceOn(blocks.get(j))) {
                    dp[i] = Math.max(dp[i], dp[j] + blocks.get(i).height);
                }
            }
        }
        
        int maxHeight = 0;
        for (int h : dp) {
            maxHeight = Math.max(maxHeight, h);
        }
        
        return maxHeight;
    }
    
    public static int solveBabylonTower(int[][] blockDimensions) {
        List<Block> allBlocks = new ArrayList<>();
        
        for (int[] dims : blockDimensions) { // 
            allBlocks.addAll(generateAllRotations(dims[0], dims[1], dims[2]));
        }
        
        return maxTowerHeight(allBlocks);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int caseNum = 1;
        
        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;
            
            int[][] blockDimensions = new int[n][3];
            for (int i = 0; i < n; i++) {
                blockDimensions[i][0] = sc.nextInt();
                blockDimensions[i][1] = sc.nextInt();
                blockDimensions[i][2] = sc.nextInt();
            }
            
            int result = solveBabylonTower(blockDimensions);
            System.out.printf("Case %d: maximum height = %d\n", caseNum, result);
            caseNum++;
        }
        
        sc.close();
    }




}


