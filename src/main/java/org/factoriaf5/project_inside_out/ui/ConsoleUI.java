package org.factoriaf5.project_inside_out.ui;

import java.util.Scanner;

import org.factoriaf5.project_inside_out.service.MomentService;
import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;

public class ConsoleUI {

    private final MomentService service;
    private final Scanner scanner;

    public ConsoleUI(MomentService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }
 private void addMoment() {

    System.out.print("Ingrese el título: ");
    String title = scanner.nextLine();

    System.out.print("Ingrese la fecha (yyyy-MM-dd): ");
    LocalDate momentDate = LocalDate.parse(scanner.nextLine());

    System.out.print("Ingrese la descripción: ");
    String description = scanner.nextLine();

    System.out.println("\nSeleccione una emoción:");

    Emotion[] emotions = Emotion.values();

    for (int i = 0; i < emotions.length; i++) {
        System.out.println((i + 1) + ". " + emotions[i]);
    }

    System.out.print("Ingrese una opción: ");
    int option = Integer.parseInt(scanner.nextLine());

    Emotion emotion = emotions[option - 1];

    service.createMoment(title, description, emotion, momentDate);

    System.out.println("\nMomento vivido añadido correctamente.");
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
                 addMoment();
                 break;

            case 2:
                showAllMoments();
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
        private void showAllMoments() {
    service.getAllMoments()
            .forEach(System.out::println);
}
}