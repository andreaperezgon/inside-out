package org.factoriaf5.project_inside_out.repository;

import java.util.HashMap;
import java.util.Map;

import org.factoriaf5.project_inside_out.model.Moment;

public class MomentRepository {

    private final Map<Integer, Moment> moments;
    private int nextId;

    public MomentRepository() {
        this.moments = new HashMap<>();
        this.nextId = 1;
    }
public void save(Moment moment) {
    moment.setId(nextId);
    moments.put(nextId, moment);
    nextId++;
}
}