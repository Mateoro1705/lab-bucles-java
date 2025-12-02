package Ejercicios;

import java.util.Scanner;

public class RegistroComidaRapida {
    public static void ComidaRapida(){
        Scanner scanner = new Scanner(System.in);
        int opcion;
        double total = 0;
        double pago;
        boolean continuar;

        do {
            System.out.println("---Menu de comida---");
            System.out.println("1. Hamburguesa $50");
            System.out.println("2. Papas $30");
            System.out.println("3. Refresco  $20");
            System.out.println("4. Salir");

            System.out.println("Ingrese una opción del menu (1-4)");
            opcion = scanner.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("Agregaste una Hamburguesa");
                    total += 50;
                    break;
                case 2:
                    System.out.println("Agregaste unas papas");
                    total += 30;
                    break;
                case 3:
                    System.out.println("Ingresaste un refresco:");
                    total += 20;
                case 4:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

            if (opcion != 4){
                System.out.println("¿Desea agregar otro producto? (true/false)");
                continuar = scanner.nextBoolean();
            }else{
                continuar = false;
            }
        }while(continuar);

        System.out.println("\n---Recibo de pago---");
        System.out.println("El valor de la cuentas es:" + total);
        System.out.println("Ingrese con cuanto va pagar");
        pago= scanner.nextDouble();

        if (pago >= total){
        System.out.println("sus vueltas son: " + (pago - total));
        }else {
            System.out.println("Lo lamento, Pago insuficiente");
        }
    }
}
