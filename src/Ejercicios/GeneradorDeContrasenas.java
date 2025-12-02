package Ejercicios;

import java.util.Random;
import java.util.Scanner;

public class GeneradorDeContrasenas {

    public static void contrasenaNuevas() {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- Generador de Contraseñas ---");
        System.out.print("Ingrese la longitud (ej. 12): ");
        int longitud = scanner.nextInt();

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789"
                + "!@#$%&*?";

        String contrasena = "";

        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(caracteres.length());
            contrasena += caracteres.charAt(index);
        }

        System.out.println("Contraseña generada: " + contrasena);
    }
}
