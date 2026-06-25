import java.util.Scanner;

public class IntegerFastMultiplication {

    public static class LinkedListInteger {
        private Node head; // Primer dígito (más a la izquierda)
        private Node tail; // Último dígito (más a la derecha)
        private int length; // Número de dígitos

        private class Node {
            int digit;      // 0-9
            Node next;      // Siguiente dígito (hacia la derecha)
            Node prev;      // Dígito anterior (hacia la izquierda)
            Node(int digit) {
                this.digit = digit;
                this.next = null;
                this.prev = null;
            }
        }

        public LinkedListInteger() {
            this.head = null;
            this.tail = null;
            this.length = 0;
        }

        public LinkedListInteger(String number) {
            this();
            if (number == null || number.isEmpty()) { // Caso de cadena vacía
                append(0);
                return;
            }
            for (char c : number.toCharArray()) { // Recorre cada carácter
                if (c >= '0' && c <= '9') {append(c - '0');} // Convierte carácter a dígito y lo añade
                else {throw new IllegalArgumentException("Invalid character in number string: " + c);}
            }
            if (length == 0) {append(0);} // Si no se añadieron dígitos, añade un 0
        }

        private void append(int digit) {
            Node newNode = new Node(digit); // Crea un nuevo nodo
            if (head == null) {
                head = tail = newNode; // Si la lista está vacía, el nuevo nodo es cabeza y cola
            } else {
                tail.next = newNode; // Añade el nuevo nodo al final
                newNode.prev = tail; // Establece el enlace hacia atrás
                tail = newNode; // Actualiza la cola
            }
            length++;
        }
        private void prepend(int digit) {
            Node newNode = new Node(digit); // Crea un nuevo nodo
            if (head == null) {
                head = tail = newNode; // Si la lista está vacía, el nuevo nodo es cabeza y cola
            } else {
                newNode.next = head; // Añade el nuevo nodo al principio
                head.prev = newNode; // Establece el enlace hacia atrás
                head = newNode; // Actualiza la cabeza
            }
            length++;
        }

        // ----------------------------------------------------------------
        // Operaciones básicas: suma, resta, desplazamiento
        // ----------------------------------------------------------------

        // Desplaza el número k posiciones a la izquierda (equivalente a multiplicar por 10^k)
        public LinkedListInteger shift(int k) {
            LinkedListInteger r = copy(); // Copia el número actual
            for (int i = 0; i < k; i++) r.append(0); // Añade k ceros al final
            return r;
        }

        // Suma de dos números representados como listas enlazadas
        public LinkedListInteger add(LinkedListInteger other) {
            LinkedListInteger r = new LinkedListInteger();
            Node n1 = tail, n2 = other.tail; // Punteros a los dígitos menos significativos
            int carry = 0;
            
            while (n1 != null || n2 != null || carry > 0) {
                int sum = (n1 != null ? n1.digit : 0) + (n2 != null ? n2.digit : 0) + carry; // Suma de dígitos y acarreo
                r.prepend(sum % 10); // Añade el dígito resultante al principio
                carry = sum / 10; // Actualiza el acarreo
                if (n1 != null) n1 = n1.prev; // Mueve al siguiente dígito
                if (n2 != null) n2 = n2.prev; // Mueve al siguiente dígito
            }
            return r;
        }

        // Resta truncada: si m < n devuelve 0
        public LinkedListInteger subtract(LinkedListInteger other) {
            if (compareTo(other) < 0) return new LinkedListInteger("0"); // Si m < n devuelve 0 (resta truncada)
            
            LinkedListInteger r = new LinkedListInteger();
            Node n1 = tail, n2 = other.tail; // Punteros a los dígitos menos significativos
            int borrow = 0;
            
            while (n1 != null) {
                int diff = n1.digit - (n2 != null ? n2.digit : 0) - borrow; // Resta de dígitos y préstamo
                if (diff < 0) { diff += 10; borrow = 1; } // Si es negativo, ajusta con préstamo
                else borrow = 0; // No hay préstamo
                r.prepend(diff);
                n1 = n1.prev;
                if (n2 != null) n2 = n2.prev; // Mueve al siguiente dígito
            }
            r.removeLeadingZeros(); // Limpia ceros a la izquierda
            return r;
        }

        // Agregar ceros a la izquierda hasta alcanzar targetLength
        private LinkedListInteger padLeft(int targetLength) {
            LinkedListInteger result = this.copy();
            while (result.length < targetLength) {
                result.prepend(0);
            }
            return result;
        }

        // Divide el número en dos partes: alta y baja. Ejemplo: 1234 -> (12, 34)
        private LinkedListInteger[] split() {
            int splitPoint = (length + 1) / 2; // ⌈n/2⌉
            LinkedListInteger high = new LinkedListInteger(); // Parte alta (X o W)
            LinkedListInteger low = new LinkedListInteger();  // Parte baja (Y o Z)
            
            Node current = head;
            int count = 0;
            
            // Primera parte (dígitos más significativos)
            while (count < length - splitPoint) {
                high.append(current.digit);
                current = current.next;
                count++;
            }
            
            // Segunda parte (dígitos menos significativos)
            while (current != null) {
                low.append(current.digit);
                current = current.next;
            }
            
            // Asegurar que no queden vacías
            if (high.length == 0) high = new LinkedListInteger("0");
            if (low.length == 0) low = new LinkedListInteger("0");
            
            return new LinkedListInteger[]{high, low};
        }

        // ----------------------------------------------------------------
        // Métodos auxiliares de comparación y limpieza
        // ----------------------------------------------------------------

        private LinkedListInteger copy() { // Crea una copia del número actual
            LinkedListInteger r = new LinkedListInteger();
            for (Node c = head; c != null; c = c.next) r.append(c.digit);
            return r;
        } 

        private int compareTo(LinkedListInteger o) { // Compara dos números representados como listas enlazadas
            if (length != o.length) return length - o.length;
            Node n1 = head, n2 = o.head;
            while (n1 != null) {
                if (n1.digit != n2.digit) return n1.digit - n2.digit;
                n1 = n1.next; n2 = n2.next;
            }
            return 0;
        }

        private void removeLeadingZeros() { // Elimina ceros a la izquierda
            while (head != null && head.digit == 0 && length > 1) { 
                head = head.next;
                if (head != null) head.prev = null;
                length--;
            }
        }
        
        public String toString() { // Convierte la lista enlazada a una cadena de texto
            StringBuilder sb = new StringBuilder();
            for (Node c = head; c != null; c = c.next) sb.append(c.digit);
            return sb.toString();
        }
    }

    public static LinkedListInteger fastMultiplication(LinkedListInteger N, LinkedListInteger M) {
        int n1 = N.length; // Número de dígitos de N
        int n2 = M.length; // Número de dígitos de M
        
        if (n1 == 1 && n2 == 1) { // Caso base: multiplicación de un solo dígito
            int product = N.head.digit * M.head.digit; // Multiplica los dígitos N y M
            return new LinkedListInteger(String.valueOf(product)); // Devuelve el producto como LinkedListInteger
        }
        // Igualar longitudes
        int n = Math.max(N.length, M.length);
        LinkedListInteger N_padded = N.padLeft(n); // Asegura que N tenga n dígitos
        LinkedListInteger M_padded = M.padLeft(n); // Asegura que M tenga n dígitos
        
        // N = 10^(⌈n/2⌉) * X + Y
        LinkedListInteger[] splitN = N_padded.split();
        LinkedListInteger X = splitN[0]; // Parte alta de N --> X
        LinkedListInteger Y = splitN[1]; // Parte baja de N --> Y
        // M = 10^(⌈n/2⌉) * W + Z
        LinkedListInteger[] splitM = M_padded.split();
        LinkedListInteger W = splitM[0]; // Parte alta de M --> W
        LinkedListInteger Z = splitM[1]; // Parte baja de M --> Z

        int halfSize = (n + 1) / 2; // ⌈n/2⌉
        // 4 multiplicaciones recursivas
        LinkedListInteger XW = fastMultiplication(X, W); // Calcula X*W
        LinkedListInteger XZ = fastMultiplication(X, Z); // Calcula X*Z
        LinkedListInteger YW = fastMultiplication(Y, W); // Calcula Y*W
        LinkedListInteger YZ = fastMultiplication(Y, Z); // Calcula Y*Z

        // Combinar usando las operaciones básicas
        // Fórmula: N*M = 10^(2⌈n/2⌉)*XW + 10^⌈n/2⌉*(XZ+YW) + YZ
        LinkedListInteger result = XW.shift(2 * halfSize)
                                    .add(XZ.add(YW).shift(halfSize))
                                    .add(YZ);
        result.removeLeadingZeros(); // Limpia ceros a la izquierda
        return result;
    }

    public static LinkedListInteger fastMultiplicationKaratsuba(LinkedListInteger N, LinkedListInteger M) {
        int n1 = N.length; // Número de dígitos de N
        int n2 = M.length; // Número de dígitos de M
        
        if (n1 == 1 && n2 == 1) { // Caso base: multiplicación de un solo dígito
            int product = N.head.digit * M.head.digit; // Multiplica los dígitos N y M
            return new LinkedListInteger(String.valueOf(product)); // Devuelve el producto como LinkedListInteger
        }
        // Igualar longitudes
        int n = Math.max(N.length, M.length);
        LinkedListInteger N_padded = N.padLeft(n); // Asegura que N tenga n dígitos
        LinkedListInteger M_padded = M.padLeft(n); // Asegura que M tenga n dígitos
        
        // N = 10^(⌈n/2⌉) * X + Y
        LinkedListInteger[] splitN = N_padded.split();
        LinkedListInteger X = splitN[0]; // Parte alta de N --> X
        LinkedListInteger Y = splitN[1]; // Parte baja de N --> Y
        // M = 10^(⌈n/2⌉) * W + Z
        LinkedListInteger[] splitM = M_padded.split();
        LinkedListInteger W = splitM[0]; // Parte alta de M --> W
        LinkedListInteger Z = splitM[1]; // Parte baja de M --> Z

        int halfSize = (n + 1) / 2; // ⌈n/2⌉
        // 3 multiplicaciones recursivas (Karatsuba)
        LinkedListInteger P = fastMultiplicationKaratsuba(X, W); // Calcula P = X*W
        LinkedListInteger Q = fastMultiplicationKaratsuba(Y, Z); // Calcula Q = Y*Z
        LinkedListInteger R = fastMultiplicationKaratsuba(X.add(Y), W.add(Z)); // Calcula R = (X+Y)*(W+Z)

        LinkedListInteger middleTerm = R.subtract(P).subtract(Q); // Calcula Coeficiente (R - P - Q) --> Coeficiente Medio

        // Fórmula: N*M = 10^(2⌈n/2⌉)*P + 10^⌈n/2⌉*(R - P - Q) + Q
        LinkedListInteger result = P.shift(2 * halfSize)
                                    .add(middleTerm.shift(halfSize))
                                    .add(Q);
        result.removeLeadingZeros(); // Limpia ceros a la izquierda
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        // Casos de prueba predefinidos
        String[][] testCases = {
            {"49568", "7094"},
            {"12345", "6789"},
            {"999", "111"},
            {"87654321", "12345"}
        };
        
        // Selección de caso de prueba
        System.out.println("Seleccione el caso de prueba:");
        System.out.println("1. N = 49568, M = 7094");
        System.out.println("2. N = 12345, M = 6789");
        System.out.println("3. N = 999, M = 111");
        System.out.println("4. N = 87654321, M = 12345");
        System.out.print("Opción: ");
        
        int caseOption = scanner.nextInt();
        
        if (caseOption < 1 || caseOption > 4) {
            System.out.println("Opción inválida");
            scanner.close();
            return;
        }
        
        LinkedListInteger N = new LinkedListInteger(testCases[caseOption - 1][0]);
        LinkedListInteger M = new LinkedListInteger(testCases[caseOption - 1][1]);
        
        // Selección de método de multiplicación
        System.out.println("\nSeleccione el método de multiplicación:");
        System.out.println("1. Fast Multiplication");
        System.out.println("2. Karatsuba");
        System.out.print("Opción: ");
        
        int methodOption = scanner.nextInt();
        
        LinkedListInteger product;
        
        if (methodOption == 1) { // Multiplicación rápida tradicional
            product = fastMultiplication(N, M);
            System.out.println("\nProduct (Fast Multiplication): " + product.toString());
        } else if (methodOption == 2) { // Multiplicación rápida de Karatsuba
            product = fastMultiplicationKaratsuba(N, M);
            System.out.println("\nProduct (Karatsuba): " + product.toString());
        } else {
            System.out.println("Opción inválida");
        }
        
        scanner.close();
    }

}
