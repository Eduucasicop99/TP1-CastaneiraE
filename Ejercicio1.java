import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        // -------------------------
        // Ejercicio 1: Validador de Nombres
        // -------------------------
        String nombreConEspacios = "   Juan Perez   ";
        System.out.println("Nombre original: \"" + nombreConEspacios + "\"");

        // 1. Limpiar espacios
        String nombreLimpio = nombreConEspacios.trim();
        System.out.println("Nombre limpio: \"" + nombreLimpio + "\"");

        // 2. Mayúsculas
        System.out.println("Nombre en mayúsculas: " + nombreLimpio.toUpperCase());

        // 3. Largo
        System.out.println("Cantidad de caracteres: " + nombreLimpio.length());

        // 4. Primera letra
        System.out.println("Primera letra: " + nombreLimpio.charAt(0));

        System.out.println("\n-------------------------\n");

        // -------------------------
        // Ejercicio 2: Filtro de Entrada
        // -------------------------
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        if (sc.hasNextInt()) {
            int edad = sc.nextInt();
            if (edad >= 18) {
                System.out.println("Es mayor de edad.");
            } else {
                System.out.println("Es menor de edad.");
            }
        } else {
            System.out.println("Error: El valor ingresado no es un número válido.");
        }

        System.out.println("\n-------------------------\n");

        // -------------------------
        // Ejercicio 3: Buscador de Frutas
        // -------------------------
        String[] frutas = {"Manzana", "Pera", "Uva", "Kiwi", "Naranja"};
        System.out.println("Frutas que contienen la letra 'a':");
        for (String fruta : frutas) {
            if (fruta.toLowerCase().contains("a")) {
                System.out.println(fruta);
            }
        }

        sc.close();
    }
}
