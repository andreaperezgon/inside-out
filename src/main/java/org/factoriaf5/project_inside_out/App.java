

package org.factoriaf5.project_inside_out;

import org.factoriaf5.project_inside_out.repository.MomentRepository;
import org.factoriaf5.project_inside_out.service.MomentService;
import org.factoriaf5.project_inside_out.ui.ConsoleUI;

public final class App {

    private App() {
    }

    public static void main(String[] args) {

        MomentRepository repository = new MomentRepository();

        MomentService service = new MomentService(repository);

        ConsoleUI consoleUI = new ConsoleUI(service);

        consoleUI.start();
    }
}

