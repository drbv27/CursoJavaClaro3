package EjeciciosClase;

import java.util.Scanner;

public class CalificacionNotas {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce tu nota (0-100):");
        double nota = lector.nextDouble();

        String calificacion; // Declaramos una variable para guardar el resultado de texto

        if (nota >= 90 && nota <= 100) {
            calificacion = "Sobresaliente";
        } else if (nota >= 70) {
            // Si el programa llega aquí, ya sabemos que la nota es < 90.
            calificacion = "Notable";
        } else if (nota >= 50) {
            // Si llega aquí, sabemos que es < 70.
            calificacion = "Aprobado";
        } else if (nota >= 0) {
            // Si llega aquí, sabemos que es < 50.
            calificacion = "Suspenso";
        } else {
            // Si ninguna de las condiciones anteriores fue verdadera.
            calificacion = "Nota inválida";
        }

        System.out.println("Tu calificación es: " + calificacion);
    }
}