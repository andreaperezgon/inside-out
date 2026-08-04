package org.factoriaf5.project_inside_out.ui;

import java.util.Scanner;

import org.factoriaf5.project_inside_out.service.MomentService;

public class ConsoleUI {

    private final MomentService service;
    private final Scanner scanner;

    public ConsoleUI(MomentService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }
    public void start() {

    boolean running = true;

    while (running) {

        System.out.println("\n===== MI DIARIO =====");
        System.out.println("1. Añadir momento");
        System.out.println("2. Ver todos los momentos");
        System.out.println("3. Eliminar un momento");
        System.out.println("4. Filtrar momentos");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");

        int option = Integer.parseInt(scanner.nextLine());

        switch (option) {

            case 1:
                System.out.println("Opción añadir momento");
                break;

            case 2:
                System.out.println("Opción ver momentos");
                break;

            case 3:
                System.out.println("Opción eliminar");
                break;

            case 4:
                System.out.println("Opción filtrar");
                break;

            case 5:
                running = false;
                System.out.println("¡Hasta la próxima!");
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }
}
}