package com.waso.incident.service;

import java.util.List;

import com.waso.incident.entity.dto.IncidentCreateDto;
import com.waso.incident.entity.dto.IncidentDto;

public interface IncidentService {
    List <IncidentDto> allIncidents();
    IncidentDto  incident(Long id);
    List<IncidentDto> ownerIncident(Long ownerId);
    List<IncidentDto> managerIncident(Long managerId);
    IncidentDto createIncident(IncidentCreateDto dto, String ownerEmail);
    IncidentDto incidentHandle(Long incidentId, String managerEmail);
    
}    
