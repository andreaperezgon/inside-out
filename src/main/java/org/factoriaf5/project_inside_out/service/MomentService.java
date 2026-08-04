package org.factoriaf5.project_inside_out.service;

import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.model.Moment;
import org.factoriaf5.project_inside_out.repository.MomentRepository;

public class MomentService {

    private final MomentRepository repository;

    public MomentService(MomentRepository repository) {
        this.repository = repository;
    }

    public Moment createMoment(
            String title,
            String description,
            Emotion emotion,
            LocalDate momentDate) {

        Moment moment = new Moment(title, description, emotion, momentDate);
        repository.save(moment);
        return moment;
    }
}