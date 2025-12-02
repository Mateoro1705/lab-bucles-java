package Ejercicios;

import java.util.Scanner;

public class CajeroAutomatico {
    public static void Cajero(){
        Scanner scanner = new Scanner(System.in);
        int saldo = 0;
        int opcion;



        do {
            System.out.println("--- Cajero Automatico ---");
            System.out.println("--- 1. Consultar saldo ---");
            System.out.println("--- 2. retirar ---");
            System.out.println("--- 3. Depositar ---");
            System.out.println("--- 4. Salir ---");

        System.out.println("Ingrese la opcion: ");
        opcion = scanner.nextInt();

        switch (opcion){
            case 1:
                System.out.println("Tu saldo actual es:" +saldo);
                break;
            case 2:
                System.out.println("Ingrese cuanto saldo desea retirar (sin puntos o comas)");
                int retirar = scanner.nextInt();
                if(retirar <= saldo){
                    System.out.println("El retiro fue exitoso");
                }else {
                    System.out.println("Fondos insuficientes");
                }
                break;
            case 3:
                System.out.println("Ingrese la cantidad a depositar (sin puntos o comas)");
                int depositar =scanner.nextInt();
                saldo += depositar;
                break;
            case 4:
                System.out.println("Gracias por contar con nosotros, que tenga un buen día");
                break;
            default:
                System.out.println("No ingreso ninguna opcion valida");
        }


        }while (opcion != 4);
        scanner.close();

    }
}
