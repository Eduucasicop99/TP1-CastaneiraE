import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class TP2_ApellidoB {

    // Ejercicio 1: Comparar LocalDateTime
    public static void ejercicio1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese fecha y hora 1 (yyyy-MM-dd HH:mm): ");
        LocalDateTime dt1 = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        System.out.print("Ingrese fecha y hora 2 (yyyy-MM-dd HH:mm): ");
        LocalDateTime dt2 = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        if (dt1.isAfter(dt2)) System.out.println("La primera es mayor.");
        else if (dt2.isAfter(dt1)) System.out.println("La segunda es mayor.");
        else System.out.println("Son iguales.");
    }

    // Ejercicio 2: Días desde nacimiento
    public static void ejercicio2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su fecha de nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.nextLine());
        LocalDate hoy = LocalDate.now();
        long dias = 0;
        LocalDate aux = nacimiento;
        while (aux.isBefore(hoy)) {
            dias++;
            aux = aux.plusDays(1);
        }
        System.out.println("Han pasado " + dias + " días desde su nacimiento.");
    }

    // Ejercicio 3: Horario actividad
    public static void ejercicio3() {
        LocalTime inicio = LocalTime.of(7,0);
        LocalTime fin = LocalTime.of(15,0);
        long minutos = Duration.between(inicio, fin).toMinutes();
        System.out.println("La jornada dura " + minutos + " minutos.");
    }

    // Ejercicio 4: Día de nacimiento
    public static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su fecha de nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.nextLine());
        System.out.println("Nació un " + nacimiento.getDayOfWeek());
    }

    // Ejercicio 5: Tiempo hasta parcial
    public static void ejercicio5() {
        LocalDateTime examen = LocalDateTime.of(2026,6,25,19,20);
        LocalDateTime ahora = LocalDateTime.now();
        Duration d = Duration.between(ahora, examen);
        System.out.println("Faltan " + d.toDays() + " días y " + d.toHours()%24 + " horas.");
        // Supongamos clases 2 veces por semana hasta el examen
        long semanas = ChronoUnit.WEEKS.between(ahora.toLocalDate(), examen.toLocalDate());
        System.out.println("Habrá aproximadamente " + (semanas*2) + " clases.");
    }

    // Ejercicio 6: Próximo cumpleaños
    public static void ejercicio6() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su fecha de nacimiento (yyyy-MM-dd): ");
        LocalDate nacimiento = LocalDate.parse(sc.nextLine());
        LocalDate hoy = LocalDate.now();
        LocalDate proximo = nacimiento.withYear(hoy.getYear());
        if (!proximo.isAfter(hoy)) proximo = proximo.plusYears(1);
        Period p = Period.between(hoy, proximo);
        System.out.println("Faltan " + p.getDays() + " días para su próximo cumpleaños.");
    }

    // Ejercicio 7: Triángulo de asteriscos
    public static void ejercicio7() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese n: ");
        int n = sc.nextInt();
        for (int i=1; i<=n; i++) {
            System.out.println("*".repeat(i));
        }
    }

    // Ejercicio 8: Consumo combustible
    public static double kmNormales(double litros) {
        return (litros / 8.0) * 100;
    }
    public static double kmDesiguales(double litros) {
        return (litros / (8*1.15)) * 100;
    }
    public static void ejercicio8() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese litros en el depósito: ");
        double litros = sc.nextDouble();
        System.out.println("Puede recorrer " + kmNormales(litros) + " km en carreteras normales.");
        System.out.println("Puede recorrer " + kmDesiguales(litros) + " km en carreteras desiguales.");
    }

    // Ejercicio 9: Cuenta billetes
    public static void ejercicio9() {
        Scanner sc = new Scanner(System.in);
        int[] billetes = {20000,10000,1000,500,200,100,50,20,10};
        System.out.print("Ingrese monto: ");
        int monto = sc.nextInt();
        for (int b : billetes) {
            int cant = monto / b;
            if (cant > 0) {
                System.out.println("$" + b + ": " + cant);
                monto %= b;
            }
        }
    }

    // Ejercicio 10: Array de calificaciones
    public static void ejercicio10() {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        double[] notas = new double[n];
        String[] alumnos = new String[n];
        String[] resultados = new String[n];
        for (int i=0; i<n; i++) {
            System.out.print("Nombre del alumno " + (i+1) + ": ");
            alumnos[i] = sc.nextLine();
            double nota;
            do {
                System.out.print("Nota (0-10): ");
                nota = sc.nextDouble();
                sc.nextLine();
            } while (nota < 0 || nota > 10);
            notas[i] = nota;
            if (nota < 5) resultados[i] = "Suspenso";
            else if (nota < 7) resultados[i] = "Bien";
            else if (nota < 9) resultados[i] = "Notable";
            else resultados[i] = "Sobresaliente";
        }
        System.out.println("\nResultados:");
        for (int i=0; i<n; i++) {
            System.out.println(alumnos[i] + " - " + notas[i] + " - " + resultados[i]);
        }
    }

    // MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- Menú de Ejercicios ---");
            System.out.println("1. Comparar LocalDateTime");
            System.out.println("2. Días desde nacimiento");
            System.out.println("3. Horario actividad");
            System.out.println("4. Día de nacimiento");
            System.out.println("5. Tiempo hasta parcial");
            System.out.println("6. Próximo cumpleaños");
            System.out.println("7. Triángulo de asteriscos");
            System.out.println("8. Consumo combustible");
            System.out.println("9. Cuenta billetes");
            System.out.println("10. Array de calificaciones");
            System.out.println("0. Salir");
            System.out.print("Elija ejercicio: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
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
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while(opcion != 0);
        sc.close();
    }
}
