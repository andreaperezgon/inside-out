package org.factoriaf5.project_inside_out.service;

import java.time.LocalDate;

import org.factoriaf5.project_inside_out.model.Emotion;
import org.factoriaf5.project_inside_out.model.Moment;
import org.factoriaf5.project_inside_out.repository.MomentRepository;
import java.util.List;
import java.util.Optional;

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
    public List<Moment> getAllMoments() {
    return repository.findAll();
}
public boolean deleteMoment(int id) {
    return repository.deleteById(id);
}
public List<Moment> getMomentsByEmotion(Emotion emotion) {
    return repository.findAll()
            .stream()
            .filter(moment -> moment.getEmotion() == emotion)
            .toList();
}
public List<Moment> getMomentsByDate(LocalDate date) {
    return repository.findAll()
            .stream()
            .filter(moment -> moment.getMomentDate().equals(date))
            .toList();
}
public boolean updateMoment(
        int id,
        String title,
        String description,
        Emotion emotion,
        LocalDate momentDate) {

    Optional<Moment> momentOptional = repository.findById(id);

    if (momentOptional.isEmpty()) {
        return false;
    }

    Moment moment = momentOptional.get();
    moment.update(title, description, emotion, momentDate);

    return true;
}
}
