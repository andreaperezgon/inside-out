package org.factoriaf5.project_inside_out.ui;

import java.util.Scanner;

import org.factoriaf5.project_inside_out.service.MomentService;
import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.service.AuthenticationService;

public class ConsoleUI {

    private final MomentService service;
    private final AuthenticationService authenticationService;
    private final Scanner scanner;
    

   public ConsoleUI(MomentService service, AuthenticationService authenticationService) {
    this.service = service;
    this.authenticationService = authenticationService;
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
private boolean login() {

    System.out.print("Ingrese la contraseña: ");
    String password = scanner.nextLine();

    if (authenticationService.authenticate(password)) {
        System.out.println("Acceso concedido.");
        return true;
    }

    System.out.println("Contraseña incorrecta.");
    return false;
}
    public void start() {
        if (!login()) {
    return;
}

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
               deleteMoment();
               break;

            case 4:
               filterMoments();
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
private void deleteMoment() {

    System.out.print("Ingrese el identificador del momento: ");
    int id = Integer.parseInt(scanner.nextLine());

    boolean deleted = service.deleteMoment(id);

    if (deleted) {
        System.out.println("Momento vivido eliminado correctamente.");
    } else {
        System.out.println("No existe ningún momento con ese identificador.");
    }
}
private void filterMoments() {

    System.out.println("\nFiltrar por:");
    System.out.println("1. Emoción");
    System.out.println("2. Fecha");
    System.out.print("Ingrese una opción: ");

    int option = Integer.parseInt(scanner.nextLine());

    switch (option) {
        case 1:
            filterByEmotion();
            break;

        case 2:
            filterByDate();
            break;

        default:
            System.out.println("Opción no válida.");
    }
}

private void filterByEmotion() {

    System.out.println("\nSeleccione una emoción:");

    Emotion[] emotions = Emotion.values();

    for (int i = 0; i < emotions.length; i++) {
        System.out.println((i + 1) + ". " + emotions[i]);
    }

    System.out.print("Ingrese una opción: ");
    int option = Integer.parseInt(scanner.nextLine());

    Emotion emotion = emotions[option - 1];

    service.getMomentsByEmotion(emotion)
            .forEach(System.out::println);
}

private void filterByDate() {

    System.out.print("Ingrese la fecha (yyyy-MM-dd): ");
    LocalDate date = LocalDate.parse(scanner.nextLine());

    service.getMomentsByDate(date)
            .forEach(System.out::println);
}
}