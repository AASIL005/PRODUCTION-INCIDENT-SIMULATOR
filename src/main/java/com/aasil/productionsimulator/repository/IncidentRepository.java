package com.aasil.productionsimulator.repository;

import com.aasil.productionsimulator.Incident;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IncidentRepository
        extends MongoRepository<Incident, String> {
}