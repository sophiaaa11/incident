package com.waso.incident.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.waso.incident.entity.dto.IncidentCreateDto;
import com.waso.incident.entity.dto.IncidentDto;
import com.waso.incident.service.IncidentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping
    public List<IncidentDto> allIncidents() {
        return incidentService.allIncidents();
    }

    @GetMapping("/{id}")
    public IncidentDto incident(@PathVariable Long id) {
        return incidentService.incident(id);
    }

    @GetMapping("/owner/{ownerId}")
    public List<IncidentDto> ownerIncident(@PathVariable Long ownerId) {
        return incidentService.ownerIncident(ownerId);
    }

    @GetMapping("/manager/{managerId}")
    public List<IncidentDto> managerIncident(@PathVariable Long managerId) {
        return incidentService.managerIncident(managerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IncidentDto createIncident(@Valid @RequestBody IncidentCreateDto dto,
                                      Authentication authentication) {
        return incidentService.createIncident(dto, authentication.getName());
    }

    @PatchMapping("/{id}/handle")
    public IncidentDto incidentHandle(@PathVariable Long id,
                                      Authentication authentication) {
        return incidentService.incidentHandle(id, authentication.getName());
    }
}