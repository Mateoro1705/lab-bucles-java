package Ejercicios;

import java.util.Scanner;

public class ControlAsistenciaClase {
    public static void asistenciaClase(){
        Scanner scanner = new Scanner(System.in);
        int numeroEstudiantes;
        String presentes="";
        String ausentes="";


        System.out.println("ingrese la cantidad de estudiantes que hay en en total:");
        numeroEstudiantes = scanner.nextInt();
        scanner.nextLine();


        for (int i=1 ; i<= numeroEstudiantes;i++){
            System.out.println("Ingrese el nombre del estudiante numero " + i + ": ");
            String nombre = scanner.nextLine();

            System.out.println("El estudiante esta presente o ausente: ");
            String estado = scanner.nextLine().toLowerCase();

            if (estado.equals("presente")){
                presentes += "\n" + nombre ;
            } else {
                ausentes += "\n" + nombre ;
            }
        }

        System.out.println("\n ---Lista estudiantes ---");
        System.out.println("Presentes:" + presentes);
        System.out.println("Ausentes:" + ausentes);


        scanner.close();


    }
}
