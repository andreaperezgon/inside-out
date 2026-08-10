

package org.factoriaf5.project_inside_out;

import org.factoriaf5.project_inside_out.repository.MomentRepository;
import org.factoriaf5.project_inside_out.service.MomentService;
import org.factoriaf5.project_inside_out.ui.ConsoleUI;
import org.factoriaf5.project_inside_out.service.AuthenticationService;
import org.factoriaf5.project_inside_out.service.CsvExportService;
public final class App {

    private App() {
    }
public static void main(String[] args) {

    MomentRepository repository = new MomentRepository();

    MomentService service = new MomentService(repository);

    AuthenticationService authenticationService = new AuthenticationService();
    CsvExportService csvExportService = new CsvExportService();

ConsoleUI consoleUI = new ConsoleUI(
        service,
        authenticationService,
        csvExportService);
    consoleUI.start();
}
}

