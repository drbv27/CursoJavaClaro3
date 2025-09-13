package soluciones;

import java.util.Scanner;

public class LoginMejorado {
    public static void main(String[] args) {
        // 1. Credenciales correctas definidas en el código
        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "Claro123";

        Scanner lector = new Scanner(System.in);

        // 2. Pedimos los datos al usuario
        System.out.println("Ingrese su nombre de usuario:");
        String usuarioIngresado = lector.nextLine();

        System.out.println("Ingrese su contraseña:");
        String contrasenaIngresada = lector.nextLine();

        // 4. Usamos condicionales para verificar los datos
        // El método .equals() es la forma correcta de comparar Strings en Java
        if (usuarioIngresado.equals(usuarioCorrecto)) {
            // Si llegamos aquí, el usuario es correcto. Ahora verificamos la contraseña.
            if (contrasenaIngresada.equals(contrasenaCorrecta)) {
                System.out.println("¡Acceso concedido!");
            } else {
                System.out.println("Error: Contraseña incorrecta.");
            }
        } else {
            // Si el primer 'if' es falso, el usuario es incorrecto.
            System.out.println("Error: Usuario no encontrado.");
        }
    }
}