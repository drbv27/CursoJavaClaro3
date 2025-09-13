package soluciones;

import java.util.Scanner;

public class NotasConValidacion {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce tu nota (0-100):");
        double nota = lector.nextDouble();

        // 1. Primero validamos si la entrada está en el rango correcto.
        if (nota < 0 || nota > 100) {
            System.out.println("Error: La nota debe estar entre 0 y 100.");
        } else {
            // 2. Si la nota es válida, procedemos a clasificarla.
            String calificacion;
            if (nota >= 90) {
                calificacion = "Sobresaliente";
            } else if (nota >= 70) {
                calificacion = "Notable";
            } else if (nota >= 50) {
                calificacion = "Aprobado";
            } else {
                calificacion = "Suspenso";
            }
            System.out.println("Tu calificación es: " + calificacion);
        }
    }
}