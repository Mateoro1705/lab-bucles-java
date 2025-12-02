package Ejercicios;

import java.util.Scanner;

public class CalculadoraDescuentos {
    public static void descuentos(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el precio del producto: ");
        double precio = scanner.nextInt();

        int [] porcentajes = {10, 20, 30, 40, 50};
        System.out.println("--- Descuentos ---");

        for (int i = 0;i < porcentajes.length;i++){
            int d = porcentajes[i];
            double precioFinal = precio * (precio * d / 100);
            int redondeado = (int) Math.round(precioFinal);
            System.out.println(d+ "% de descuento: $" +precioFinal);
        }
    }
}
