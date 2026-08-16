package org.factoriaf5.project_inside_out.ui;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.service.AuthenticationService;
import org.factoriaf5.project_inside_out.service.CsvExportService;
import org.factoriaf5.project_inside_out.service.MomentService;
import org.junit.jupiter.api.Test;

class ConsoleUITest {

    @Test
    void shouldStopWhenPasswordIsIncorrect() {

        System.setIn(new ByteArrayInputStream(
                "incorrecta\n".getBytes()));

        MomentService momentService = mock(MomentService.class);
        AuthenticationService authenticationService =
                mock(AuthenticationService.class);
        CsvExportService csvExportService =
                mock(CsvExportService.class);

        when(authenticationService.authenticate("incorrecta"))
                .thenReturn(false);

        ConsoleUI consoleUI = new ConsoleUI(
                momentService,
                authenticationService,
                csvExportService);

        consoleUI.start();
    }
    @Test
void shouldLoginAndExit() {

    System.setIn(new ByteArrayInputStream(
            "insideout123\n7\n".getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldAddMoment() {

    String input =
            "insideout123\n"
                    + "1\n"
                    + "Un buen dia\n"
                    + "2026-08-12\n"
                    + "Fui a la playa\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldShowAllMoments() {

    String input =
            "insideout123\n"
                    + "2\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.getAllMoments())
            .thenReturn(java.util.List.of());

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldDeleteMoment() {

    String input =
            "insideout123\n"
                    + "3\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.deleteMoment(1))
            .thenReturn(true);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldShowMessageWhenMomentDoesNotExist() {

    String input =
            "insideout123\n"
                    + "3\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.deleteMoment(1))
            .thenReturn(false);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldUpdateMoment() {

    String input =
            "insideout123\n"
                    + "4\n"
                    + "1\n"
                    + "Titulo modificado\n"
                    + "2026-08-12\n"
                    + "Descripcion modificada\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.updateMoment(
            1,
            "Titulo modificado",
            "Descripcion modificada",
            Emotion.ALEGRIA,
            LocalDate.of(2026, 8, 12)))
            .thenReturn(true);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldShowMessageWhenUpdateMomentDoesNotExist() {

    String input =
            "insideout123\n"
                    + "4\n"
                    + "1\n"
                    + "Titulo modificado\n"
                    + "2026-08-12\n"
                    + "Descripcion modificada\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.updateMoment(
            1,
            "Titulo modificado",
            "Descripcion modificada",
            Emotion.ALEGRIA,
            LocalDate.of(2026, 8, 12)))
            .thenReturn(false);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldFilterMomentsByEmotion() {

    String input =
            "insideout123\n"
                    + "5\n"
                    + "1\n"
                    + "1\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.getMomentsByEmotion(Emotion.ALEGRIA))
            .thenReturn(java.util.List.of());

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldFilterMomentsByDate() {

    String input =
            "insideout123\n"
                    + "5\n"
                    + "2\n"
                    + "2026-08-12\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    when(momentService.getMomentsByDate(LocalDate.of(2026, 8, 12)))
            .thenReturn(java.util.List.of());

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
@Test
void shouldShowInvalidOption() {

    String input =
            "insideout123\n"
                    + "99\n"
                    + "7\n";

    System.setIn(new ByteArrayInputStream(input.getBytes()));

    MomentService momentService = mock(MomentService.class);
    AuthenticationService authenticationService =
            mock(AuthenticationService.class);
    CsvExportService csvExportService =
            mock(CsvExportService.class);

    when(authenticationService.authenticate("insideout123"))
            .thenReturn(true);

    ConsoleUI consoleUI = new ConsoleUI(
            momentService,
            authenticationService,
            csvExportService);

    consoleUI.start();
}
}