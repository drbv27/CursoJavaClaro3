package EjeciciosClase;

import java.util.Scanner;

public class ParOImpar {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingresa un número entero:");
        int numero = lector.nextInt();

        // Si el residuo de dividir entre 2 es 0, el número es par.
        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " es PAR.");
        } else {
            System.out.println("El número " + numero + " es IMPAR.");
        }
    }
}