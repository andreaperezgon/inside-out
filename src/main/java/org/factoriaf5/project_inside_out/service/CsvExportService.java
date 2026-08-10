package org.factoriaf5.project_inside_out.service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.factoriaf5.project_inside_out.model.Moment;

public class CsvExportService {

    public boolean export(List<Moment> moments, String fileName) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("id,titulo,descripcion,emocion,fechaMomento,fechaCreacion,fechaModificacion\n");

            for (Moment moment : moments) {

                writer.write(
                        moment.getId() + ","
                                + "\"" + moment.getTitle() + "\","
                                + "\"" + moment.getDescription() + "\","
                                + moment.getEmotion() + ","
                                + moment.getMomentDate() + ","
                                + moment.getCreatedAt() + ","
                                + moment.getUpdatedAt()
                                + "\n");
            }

            return true;

        } catch (IOException e) {
            return false;
        }
    }
}