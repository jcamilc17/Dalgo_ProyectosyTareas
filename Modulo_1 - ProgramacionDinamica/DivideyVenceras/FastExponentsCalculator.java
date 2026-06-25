public class FastExponentsCalculator {

    public static int fastExponent(int base, int exponent) {
        if (exponent < 1) { // Caso Base exponente 0
            return 1;
        }
        if (exponent % 2 == 0) { // Exponente es par
            int halfExponent = exponent / 2; // Calcular la mitad del exponente
            int newBase = fastExponent(base, halfExponent); // Llamada recursiva con la mitad del exponente
            return newBase * newBase; // B^n = (B^(n/2))^2
        } else { // Exponente es impar
            return base * fastExponent(base, exponent - 1); // B^n = B * B^(n-1)
        }
    }

    public static void main(String[] args) {
        int base = 2;
        int exponent = 10;
        int result = fastExponent(base, exponent);
        System.out.println(base + " raised to the power of " + exponent + " is: " + result);
    }


}
