package EjeciciosClase;

public class OperadoresLogicos {
    public static void main(String[] args) {
        int edad = 25;
        boolean tieneLicencia = true;

        // Operador && (Y - AND): Ambas condiciones deben ser verdaderas.
        // ¿Es mayor de 18 Y tiene licencia?
        boolean puedeConducir = edad >= 18 && tieneLicencia;
        System.out.println("¿Puede conducir? " + puedeConducir);

        // Operador || (O - OR): Al menos una condición debe ser verdadera.
        boolean esEstudiante = false;
        boolean esAdultoMayor = edad > 65;
        boolean tieneDescuento = esEstudiante || esAdultoMayor;
        System.out.println("¿Tiene descuento para el museo? " + tieneDescuento);

        // Operador ! (NO - NOT): Invierte el valor booleano.
        boolean estaLloviendo = false;
        boolean podemosSalir = !estaLloviendo;
        System.out.println("¿Podemos salir a caminar? " + podemosSalir);

        // Combinación de operadores
        // Se pueden usar paréntesis para controlar el orden de evaluación.
        boolean tieneAccesoEspecial = (edad > 65 || esEstudiante) && tieneLicencia;
        System.out.println("¿Tiene acceso especial al parqueo? " + tieneAccesoEspecial);
    }
}