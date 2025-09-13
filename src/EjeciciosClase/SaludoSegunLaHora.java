package EjeciciosClase;

import java.util.Scanner;

public class SaludoSegunLaHora {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce la hora del día (formato 0-23):");
        int hora = lector.nextInt();

        if (hora >= 0 && hora < 12) {
            System.out.println("¡Buenos días!");
        } else if (hora >= 12 && hora < 18) {
            System.out.println("¡Buenas tardes!");
        } else if (hora >= 18 && hora <= 23) {
            System.out.println("¡Buenas noches!");
        } else {
            System.out.println("Hora inválida.");
        }
    }
}