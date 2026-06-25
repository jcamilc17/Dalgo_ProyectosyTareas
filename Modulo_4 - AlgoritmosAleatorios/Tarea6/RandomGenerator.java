public class RandomGenerator {

    public static int randomBit() {
        // Genera un bit random (0 o 1) con misma probabilidad
        return (int) (Math.random() * 2);
    }

    public static int randomInt(int a, int b) {
        // Numero de valores posibles en el rango [a, b)
        int range = b - a;
        // Calculamos cantidad de bits para representar range - 1
        int bitsNeeded = 0;
        int temp = range - 1;
        // Calculamos el número de bits necesarios
        while (temp > 0) {
            // Incrementamos el contador de bits necesarios
            bitsNeeded++;
            // Hacemos un shift a la derecha para contar los bits
            temp >>= 1;
        }
        // Generamos un número hasta obtener un valor en el rango [0, range)
        int result;
        do {
            result = 0;
            for (int i = 0; i < bitsNeeded; i++) {
                    // Generamos un bit y lo agregamos al resultado
                    result = (result << 1) | randomBit();
                }
        // Repetimos hasta que el resultado esté dentro del rango permitido
        } while (result >= range);
        // Devolvemos el resultado ajustado al rango [a, b)
        return a + result;
    }

    public static void main(String[] args) {
        // Prueba de randomInt
        System.out.println("Random integer between 5 and 10: " + randomInt(5, 10));
        System.out.println("Random integer between 0 and 100: " + randomInt(0, 100));
    }
}
