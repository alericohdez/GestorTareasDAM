package javaapplication77;

import java.util.Scanner;

public class JavaApplication77 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("1. Añadir tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                System.out.print("Introduce la descripción de la tarea: ");
                String desc = scanner.nextLine();
                gestor.añadirTarea(desc);
            } else if (opcion == 2) {
                gestor.mostrarTareas();
            }
        }
        scanner.close();
    }
}
