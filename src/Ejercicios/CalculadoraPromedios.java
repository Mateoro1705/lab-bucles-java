package Ejercicios;

import java.util.Scanner;

public class CalculadoraPromedios {

    public static void promedios() {

        Scanner scanner = new Scanner(System.in);
        int cantidadNotas;
        double suma = 0;

        System.out.println("Ingrese cuántas calificaciones quiere ingresar: ");
        cantidadNotas = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= cantidadNotas; i++) {
            System.out.println("Ingrese la nota número " + i + ": ");
            double nota = scanner.nextDouble();
            suma += nota;
        }

        double promedio = suma / cantidadNotas;

        if (promedio < 6) {
            System.out.println("Reprobado, nota final: " + promedio);
        } else if (promedio < 8) {
            System.out.println("Aprobado, nota final: "+ promedio);
        } else {
            System.out.println("Excelente, nota final: " + promedio);
        }
    }
}
