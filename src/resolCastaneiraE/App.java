package resolCastaneiraE;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Seleccione el ejercicio a ejecutar (1 - 14):");
        Scanner scanner = new Scanner(System.in);
        int ejercicio = scanner.nextInt();

        switch (ejercicio) {
            case 1:
                Ejercicio1.ejecutar();
                // Ejercicio1 ej1 = new Ejercicio1();
                // ej1.ejecutar();
                break;
            case 2:
                System.out.println("Ejercicio 2 seleccionado.");
                break;
            default:
                System.out.println("Ejercicio no válido. Por favor, seleccione un número entre 1 y 14.");
        }

        scanner.close();
    }
}
