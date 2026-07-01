package com.aasil.productionsimulator.controller;

import com.aasil.productionsimulator.Incident;
import com.aasil.productionsimulator.IncidentService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping
    public Incident create(@RequestBody Incident incident) {
        return service.create(incident);
    }

    @GetMapping
    public List<Incident> getAll() {
        return service.getAll();
    }
}