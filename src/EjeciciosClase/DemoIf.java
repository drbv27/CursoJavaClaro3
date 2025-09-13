package EjeciciosClase;

public class DemoIf {
    public static void main(String[] args) {
        boolean estaLloviendo = true;

        System.out.println("Revisando el clima antes de salir...");

        if (estaLloviendo == true) { // Podríamos simplificarlo a solo 'if (estaLloviendo)'
            System.out.println("¡Está lloviendo!");
            System.out.println("No olvides llevar un paraguas.");
        }

        System.out.println("Que tengas un buen día."); // Esta línea está fuera, siempre se ejecuta.
    }
}