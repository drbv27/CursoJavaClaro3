package EjeciciosClase;

import java.util.Scanner;

public class DemoIfElse {
    public static void main(String[] args) {
        // --- Demostración de 'if' ---
        int temperatura = 15;
        System.out.println("Revisando la temperatura...");

        if (temperatura < 20) {
            // Este bloque solo se ejecuta si la condición es 'true'.
            System.out.println("Hace fresco.");
            System.out.println("Recomendación: llevar una chaqueta.");
        }

        System.out.println("--- Fin de la revisión del clima. ---");
        System.out.println(); // Imprime una línea en blanco para separar

        // --- Demostración de 'if-else' ---
        Scanner lector = new Scanner(System.in);
        System.out.println("Por favor, introduce tu edad:");
        int edad = lector.nextInt();

        if (edad >= 18) {
            // Este bloque se ejecuta si la edad es 18 o más.
            System.out.println("Acceso permitido. Eres mayor de edad.");
        } else {
            // Este bloque se ejecuta si la condición del 'if' fue 'false'.
            System.out.println("Acceso denegado. Eres menor de edad.");
        }

        System.out.println("Gracias por usar nuestro sistema de verificación.");
    }
}