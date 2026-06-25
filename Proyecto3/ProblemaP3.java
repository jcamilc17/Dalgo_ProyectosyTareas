import java.util.Scanner;

public class ProblemaP3 {

    public static String lcs(String a, String b) {
        int m = a.length();
        int n = b.length();
        int[][] c = new int[m + 1][n + 1];
        // DP iterativo
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // Si los caracteres Coinciden, se suma 1 al len de LCS encontrado hasta ahora
                if (a.charAt(i - 1) == b.charAt(j - 1)) { 
                    c[i][j] = c[i - 1][j - 1] + 1;
                } else {
                    // Si no coinciden, vemos el maximo LCS sin caracter de a o sin caracter de b
                    c[i][j] = Math.max(c[i][j - 1], c[i - 1][j]);
                }
            }
        }
        // Backtracking iterativo
        StringBuilder sb = new StringBuilder();
        // Empezamor desde el final de la matriz para reconstruir LCS
        int i = m, j = n;
        // Mientras no hayamos llegado al inicio de alguna de las cadenas
        while (i > 0 && j > 0) {
            // Si caracter de a y b coinciden
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                // Es parte de LCS, lo agregamos al resultado y movemos diagonalmente
                sb.append(a.charAt(i - 1));
                i--;
                j--;
                // Si no coinciden, nos movemos al mayor valor de LCS encontrado
            } else if (c[i - 1][j] >= c[i][j - 1]) {
                // Nos movemos hacia arriba descartando el caracter de a
                i--;
            } else {
                // Nos movemos hacia la izquierda descartando el caracter de b
                j--;
            }
        }
        // Invertimos el resultado para obtener la LCS en el orden correcto
        return sb.reverse().toString();
    }

    public static String solveLCS(String[] cadenas) {
        // Empezamos con la 1ra cadena  y vamos calculando el LCS con cada una de las siguientes
        String resultado = cadenas[0];
        for (int i = 1; i < cadenas.length; i++) {
            // Calculamos el LCS entre el resultado actual y la siguiente cadena
            resultado = lcs(resultado, cadenas[i]);
            // Si en algun momento el resultado es vacio, no hay LCS comun entre todas las cadenas
            if (resultado.isEmpty()) break;
        }
        return resultado;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int t = 0; t < T; t++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String[] cadenas = new String[n];
            for (int i = 0; i < n; i++) {
                cadenas[i] = sc.next();
            }
            System.out.println(solveLCS(cadenas));
        }
        sc.close();
    }
}
