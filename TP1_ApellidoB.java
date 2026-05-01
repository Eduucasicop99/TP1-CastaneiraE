import java.util.*;

public class TP1_ApellidoB {

    // Ejercicio 1: Saludador
    public static void ejercicio1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        System.out.println("¡Hola " + nombre + "!");
    }

    // Ejercicio 2: Número Par
    public static void ejercicio2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();
        if (numero % 2 == 0) System.out.println(numero + " es par.");
        else System.out.println(numero + " no es par.");
    }

    // Ejercicio 3: Tabla de multiplicar
    public static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // Ejercicio 4: Contar vocales
    public static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine().toLowerCase();
        int contador = 0;
        for (char c : palabra.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) contador++;
        }
        System.out.println("La palabra tiene " + contador + " vocales.");
    }

    // Ejercicio 5: Palíndromo
    public static void ejercicio5() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine().toLowerCase();
        String invertida = new StringBuilder(palabra).reverse().toString();
        if (palabra.equals(invertida)) System.out.println("Es palíndromo.");
        else System.out.println("No es palíndromo.");
    }

    // Ejercicio 6: Adivina el número
    public static void ejercicio6() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secreto = rand.nextInt(100) + 1, intento;
        do {
            System.out.print("Adivine el número (1-100): ");
            intento = sc.nextInt();
            if (intento < secreto) System.out.println("Más alto.");
            else if (intento > secreto) System.out.println("Más bajo.");
        } while (intento != secreto);
        System.out.println("¡Correcto!");
    }

    // Ejercicio 7: Menú interactivo
    public static void ejercicio7() {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- Menú de operaciones ---");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("0. Volver al menú principal");
            System.out.print("Elija opción: ");
            opcion = sc.nextInt();



            switch (opcion) {
                case 1:
                    System.out.print("Ingrese dos números: ");
                    int a = sc.nextInt(), b = sc.nextInt();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Ingrese dos números: ");
                    a = sc.nextInt(); b = sc.nextInt();
                    System.out.println("Resultado: " + (a - b));
                    break;
                 case 3:
                System.out.print("Ingrese dos números: ");
                a = sc.nextInt(); b = sc.nextInt();
                System.out.println("Resultado: " + (a * b));
                break;
                case 4:
                System.out.print("Ingrese dos números: ");
                a = sc.nextInt(); b = sc.nextInt();
                if (b != 0) {
                    System.out.println("Resultado: " + ((double)a / b));
                } else {
                    System.out.println("Error: no se puede dividir por cero.");
                }
                break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    // Ejercicio 8: Conversor de temperatura
    public static void ejercicio8() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese temperatura: ");
        double temp = sc.nextDouble();
        System.out.print("¿Está en Celsius (C) o Fahrenheit (F)? ");
        char tipo = sc.next().toUpperCase().charAt(0);
        if (tipo == 'C') {
            double f = (temp * 9/5) + 32;
            System.out.println(temp + " °C = " + f + " °F");
        } else if (tipo == 'F') {
            double c = (temp - 32) * 5/9;
            System.out.println(temp + " °F = " + c + " °C");
        }
    }

    // Ejercicio 9: Cuenta palabras
    public static void ejercicio9() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un texto: ");
        String texto = sc.nextLine();
        String[] palabras = texto.trim().split("[\\s,.;]+");
        System.out.println("Cantidad de palabras: " + palabras.length);
    }

    // Ejercicio 10: Validar contraseña segura
    public static void ejercicio10() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una contraseña: ");
        String pass = sc.nextLine();
        int mayus = 0, minus = 0, digitos = 0;
        for (char c : pass.toCharArray()) {
            if (Character.isUpperCase(c)) mayus++;
            else if (Character.isLowerCase(c)) minus++;
            else if (Character.isDigit(c)) digitos++;
        }
        if (pass.length() >= 8 && mayus >= 2 && minus >= 3 && digitos >= 2)
            System.out.println("Contraseña segura.");
        else
            System.out.println("Contraseña insegura.");
    }

    // Ejercicio 11: Fibonacci recursivo
    public static int fib(int n) {
        if (n <= 2) return 1;
        return fib(n-1) + fib(n-2);
    }
    public static void ejercicio11() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese n: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }

    // Ejercicio 12: Arreglo unidimensional
    public static void ejercicio12() {
        Scanner sc = new Scanner(System.in);
        Integer[] numeros = new Integer[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }
        Arrays.sort(numeros, Collections.reverseOrder());
        System.out.println("Ordenados de mayor a menor:");
        for (int n : numeros) System.out.print(n + " ");
        System.out.println();
    }

    // MAIN con menú para elegir ejercicio
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- Menú de Ejercicios ---");
            System.out.println("1. Saludador");
            System.out.println("2. Número Par");
            System.out.println("3. Tabla de multiplicar");
            System.out.println("4. Contar vocales");
            System.out.println("5. Palíndromo");
            System.out.println("6. Adivina el número");
            System.out.println("7. Menú interactivo (suma/resta/dividir/multiplicar)");
            System.out.println("8. Conversor de temperatura");
            System.out.println("9. Cuenta palabras");
            System.out.println("10. Validar contraseña");
            System.out.println("11. Fibonacci");
            System.out.println("12. Arreglo unidimensional");
            System.out.println("0. Salir");
            System.out.print("Elija ejercicio: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: ejercicio1(); break;
                case 2: ejercicio2(); break;
                case 3: ejercicio3(); break;
                case 4: ejercicio4(); break;
                case 5: ejercicio5(); break;
                case 6: ejercicio6(); break;
                case 7: ejercicio7(); break;
                case 8: ejercicio8(); break;
                case 9: ejercicio9(); break;
                case 10: ejercicio10(); break;
                case 11: ejercicio11(); break;
                case 12: ejercicio12(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}