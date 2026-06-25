public class PseudorandomGenerator {

    public static String bbsGenerator (int seed, int N) {
        int M = 113 * 199; // Sea M = pq donde p = 113 y q = 199
        StringBuilder bits = new StringBuilder();
        long x = seed; // X_0 = seed
        for (int i = 0; i < N; i++) {
            x = (x * x) % M; // f(X_{n+1}) = (X_n)^2 mod M
            bits.append(x % 2); // g(X_n) = X_n mod 2
        }
        return bits.toString(); // Devolvemos la cadena de bits generada
    }

    public static void main(String[] args) {
        // (2) Seed = últimos 4 dígitos del código estudiantil (202322445)
        System.out.println("Seed = 2445, N = 64:");
        System.out.println(PseudorandomGenerator.bbsGenerator(2445, 64));

        // (3) Seed = 2027
        System.out.println("Seed = 2027, N = 64:");
        System.out.println(PseudorandomGenerator.bbsGenerator(2027, 64));
    }
}
