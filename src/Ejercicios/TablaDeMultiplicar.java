package Ejercicios;

import java.util.Scanner;

public class TablaDeMultiplicar {
    public static void tabla(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la tabla de multiplicar a mostrar:");
        int numero = scanner.nextInt();
        int contador =1;

        System.out.println("--- Tabla de multiplicar ---");

        while (contador <= 10){
            System.out.println(numero + "x" + contador + "=" + (numero * contador));
            String nombre = scanner.nextLine();
            contador++;
        }


    }
}
