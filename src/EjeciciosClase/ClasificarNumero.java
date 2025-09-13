package EjeciciosClase;

import java.util.Scanner;

public class ClasificarNumero {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce un número cualquiera (puede ser positivo, negativo o cero):");
        double numero = lector.nextDouble();

        // Java evalúa las condiciones en orden.
        // Se detiene en la primera que sea verdadera.
        if (numero > 0) {
            System.out.println("El número es POSITIVO.");
        } else if (numero < 0) {
            System.out.println("El número es NEGATIVO.");
        } else {
            // Si no es ni mayor ni menor que cero, solo puede ser cero.
            System.out.println("El número es CERO.");
        }
    }
}