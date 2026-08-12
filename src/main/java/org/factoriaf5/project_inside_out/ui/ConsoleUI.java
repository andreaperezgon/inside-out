package org.factoriaf5.project_inside_out.ui;

import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.service.AuthenticationService;
import org.factoriaf5.project_inside_out.service.CsvExportService;
import org.factoriaf5.project_inside_out.service.MomentService;

public class ConsoleUI {

    private final MomentService service;
    private final AuthenticationService authenticationService;
    private final CsvExportService csvExportService;
    private final Scanner scanner;

    private boolean running;

    public ConsoleUI(
            MomentService service,
            AuthenticationService authenticationService,
            CsvExportService csvExportService) {

        this.service = service;
        this.authenticationService = authenticationService;
        this.csvExportService = csvExportService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        if (!login()) {
            return;
        }

        running = true;

        Map<Integer, Runnable> menuActions = Map.of(
                1, this::addMoment,
                2, this::showAllMoments,
                3, this::deleteMoment,
                4, this::updateMoment,
                5, this::filterMoments,
                6, this::exportCsv,
                7, this::exit);

        while (running) {
            showMenu();

            int option = Integer.parseInt(scanner.nextLine());

            menuActions.getOrDefault(
                    option,
                    this::showInvalidOption)
                    .run();
        }
    }

    private void showMenu() {

        System.out.println("\n===== MI DIARIO =====");
        System.out.println("1. Añadir momento");
        System.out.println("2. Ver todos los momentos");
        System.out.println("3. Eliminar un momento");
        System.out.println("4. Modificar un momento");
        System.out.println("5. Filtrar momentos");
        System.out.println("6. Exportar momentos a CSV");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void addMoment() {

        System.out.print("Ingrese el título: ");
        String title = scanner.nextLine();

        System.out.print("Ingrese la fecha (yyyy-MM-dd): ");
        LocalDate momentDate = LocalDate.parse(scanner.nextLine());

        System.out.print("Ingrese la descripción: ");
        String description = scanner.nextLine();

        Emotion emotion = selectEmotion();

        service.createMoment(
                title,
                description,
                emotion,
                momentDate);

        System.out.println("Momento vivido añadido correctamente.");
    }

    private void showAllMoments() {

        System.out.println("\nLista de momentos vividos:");

        service.getAllMoments()
                .forEach(System.out::println);
    }

    private void deleteMoment() {

        System.out.print("Ingrese el identificador del momento: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean deleted = service.deleteMoment(id);

        Map<Boolean, String> messages = Map.of(
                true, "Momento vivido eliminado correctamente.",
                false, "No existe ningún momento con ese identificador.");

        System.out.println(messages.get(deleted));
    }

    private void updateMoment() {

        System.out.print("Ingrese el identificador del momento: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nuevo título: ");
        String title = scanner.nextLine();

        System.out.print("Nueva fecha (yyyy-MM-dd): ");
        LocalDate momentDate = LocalDate.parse(scanner.nextLine());

        System.out.print("Nueva descripción: ");
        String description = scanner.nextLine();

        Emotion emotion = selectEmotion();

        boolean updated = service.updateMoment(
                id,
                title,
                description,
                emotion,
                momentDate);

        Map<Boolean, String> messages = Map.of(
                true, "Momento actualizado correctamente.",
                false, "No existe ningún momento con ese identificador.");

        System.out.println(messages.get(updated));
    }

    private void filterMoments() {

        System.out.println("\nFiltrar por:");
        System.out.println("1. Emoción");
        System.out.println("2. Fecha");
        System.out.print("Ingrese una opción: ");

        int option = Integer.parseInt(scanner.nextLine());

        Map<Integer, Runnable> filterActions = Map.of(
                1, this::filterByEmotion,
                2, this::filterByDate);

        filterActions.getOrDefault(
                option,
                this::showInvalidOption)
                .run();
    }

    private void filterByEmotion() {

        Emotion emotion = selectEmotion();

        service.getMomentsByEmotion(emotion)
                .forEach(System.out::println);
    }

    private void filterByDate() {

        System.out.print("Ingrese la fecha (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        service.getMomentsByDate(date)
                .forEach(System.out::println);
    }

    private Emotion selectEmotion() {

        System.out.println("\nSeleccione una emoción:");

        Emotion[] emotions = Emotion.values();

        for (int i = 0; i < emotions.length; i++) {
            System.out.println((i + 1) + ". " + emotions[i]);
        }

        System.out.print("Ingrese una opción: ");
        int option = Integer.parseInt(scanner.nextLine());

        return emotions[option - 1];
    }

    private boolean login() {

        System.out.print("Ingrese la contraseña: ");
        String password = scanner.nextLine();

        boolean authenticated = authenticationService.authenticate(password);

        Map<Boolean, String> messages = Map.of(
                true, "Acceso concedido.",
                false, "Contraseña incorrecta.");

        System.out.println(messages.get(authenticated));

        return authenticated;
    }

    private void exportCsv() {

        boolean exported = csvExportService.export(
                service.getAllMoments(),
                "momentos.csv");

        Map<Boolean, String> messages = Map.of(
                true, "Archivo CSV generado correctamente.",
                false, "No se pudo generar el archivo CSV.");

        System.out.println(messages.get(exported));
    }

    private void exit() {

        running = false;
        System.out.println("¡Hasta la próxima!");
    }

    private void showInvalidOption() {

        System.out.println("Opción no válida.");
    }
}
