package org.factoriaf5.project_inside_out;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.model.Moment;
import org.factoriaf5.project_inside_out.repository.MomentRepository;
import org.factoriaf5.project_inside_out.service.MomentService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
    @Test
void shouldGetAllMoments() {

    MomentRepository repository = new MomentRepository();
    MomentService service = new MomentService(repository);

    service.createMoment(
            "Graduación",
            "Terminé mis estudios",
            Emotion.ALEGRIA,
            LocalDate.of(2026, 6, 20));

    service.createMoment(
            "Día complicado",
            "Tuve un día difícil",
            Emotion.TRISTEZA,
            LocalDate.of(2026, 7, 15));

    List<Moment> moments = service.getAllMoments();

    assertEquals(2, moments.size());
}
@Test
void shouldDeleteMoment() {

    MomentRepository repository = new MomentRepository();
    MomentService service = new MomentService(repository);

    Moment moment = service.createMoment(
            "Momento para borrar",
            "Este momento será eliminado",
            Emotion.TRISTEZA,
            LocalDate.of(2026, 8, 10));

    boolean deleted = service.deleteMoment(moment.getId());

    assertTrue(deleted);
    assertEquals(0, service.getAllMoments().size());
}

@Test
void shouldReturnFalseWhenDeletingNonExistingMoment() {

    MomentRepository repository = new MomentRepository();
    MomentService service = new MomentService(repository);

    boolean deleted = service.deleteMoment(999);

    assertFalse(deleted);
}
}