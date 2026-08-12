package org.factoriaf5.project_inside_out;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.model.Moment;
import org.factoriaf5.project_inside_out.repository.MomentRepository;
import org.factoriaf5.project_inside_out.service.MomentService;
import org.junit.jupiter.api.Test;

public class MomentServiceTest {

    @Test
    void shouldCreateMoment() {

        MomentRepository repository = new MomentRepository();
        MomentService service = new MomentService(repository);

        Moment moment = service.createMoment(
                "Primer día",
                "Hoy ha sido un buen día",
                Emotion.ALEGRIA,
                LocalDate.of(2026, 8, 12));

        assertNotNull(moment);
        assertEquals("Primer día", moment.getTitle());
        assertEquals("Hoy ha sido un buen día", moment.getDescription());
        assertEquals(Emotion.ALEGRIA, moment.getEmotion());
        assertEquals(LocalDate.of(2026, 8, 12), moment.getMomentDate());

        assertEquals(1, service.getAllMoments().size());
    }
}