package org.factoriaf5.project_inside_out.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.model.Moment;
import org.junit.jupiter.api.Test;

class CsvExportServiceTest {

    private final CsvExportService csvExportService = new CsvExportService();

    @Test
    void shouldExportMomentsToCsv() throws Exception {

        Moment moment = new Moment(
                "Dia feliz",
                "Fui a la playa",
                Emotion.ALEGRIA,
                LocalDate.of(2026, 8, 12));

        moment.setId(1);

        Path tempFile = Files.createTempFile("moments-", ".csv");

        boolean result = csvExportService.export(
                List.of(moment),
                tempFile.toString());

        assertTrue(result);

        String content = Files.readString(tempFile);

        assertTrue(content.contains("Dia feliz"));
        assertTrue(content.contains("Fui a la playa"));
        assertTrue(content.contains("ALEGRIA"));

        Files.deleteIfExists(tempFile);
    }

    @Test
    void shouldReturnFalseWhenFileCannotBeCreated() {

        String invalidPath = "carpeta_que_no_existe/archivo.csv";

        boolean result = csvExportService.export(
                List.of(),
                invalidPath);

        assertFalse(result);
    }
}