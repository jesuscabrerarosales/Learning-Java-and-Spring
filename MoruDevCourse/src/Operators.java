public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Operadores aritméticos
        System.out.println("Suma: " + (a + b)); // 15
        System.out.println("Resta: " + (a - b)); // 5
        System.out.println("Multiplicación: " + (a * b)); // 50
        System.out.println("División: " + (a / b)); // 2
        System.out.println("Módulo: " + (a % b)); // 0

        // Operadores de asignación
        a += 5; // a = a + 5
        System.out.println("Asignación suma: " + a); // 15

        // Operadores de comparación
        System.out.println("Igualdad: " + (a == b)); // false
        System.out.println("Desigualdad: " + (a != b)); // true
        System.out.println("Mayor que: " + (a > b)); // true
        System.out.println("Menor que: " + (a < b)); // false

        // Operadores lógicos
        boolean x = true;
        boolean y = false;
        System.out.println("AND lógico: " + (x && y)); // false
        System.out.println("OR lógico: " + (x || y)); // true
        System.out.println("NOT lógico: " + (!x)); // false
    }
}
