package com.waso.incident.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.waso.incident.entity.dto.IncidentCreateDto;
import com.waso.incident.entity.dto.IncidentDto;
import com.waso.incident.repository.CondominiumRepository;
import com.waso.incident.repository.IncidentRepository;
import com.waso.incident.repository.LotRepository;
import com.waso.incident.repository.UserRepository;
import com.waso.incident.service.IncidentService;
import com.waso.incident.entity.enums.IncidentStatus;
import com.waso.incident.entity.enums.Role;
import com.waso.incident.entity.model.Condominium;
import com.waso.incident.entity.model.Incident;
import com.waso.incident.entity.model.Lot;
import com.waso.incident.entity.model.User;


@Service
@Transactional(readOnly = true)
public class IncidentServiceImpl implements IncidentService{

    private final IncidentRepository incidentRepository;
    private final CondominiumRepository condominiumRepository;
    private final LotRepository lotRepository;
    private final UserRepository userRepository;

    public IncidentServiceImpl(IncidentRepository incidentRepository,
                               CondominiumRepository condominiumRepository,
                               LotRepository lotRepository,
                               UserRepository userRepository) {
        this.incidentRepository = incidentRepository;
        this.condominiumRepository = condominiumRepository;
        this.lotRepository = lotRepository;
        this.userRepository = userRepository;
    }
    @Override
    public List<IncidentDto> allIncidents() {
        return incidentRepository.findAll().stream()
                .map(IncidentDto::from)
                .toList();
    }

    @Override
    public IncidentDto incident(Long id) {
        return IncidentDto.from(getIncident(id));
    }

    @Override
    public List<IncidentDto> ownerIncident(Long ownerId) {
        return incidentRepository.findByOwnerId(ownerId).stream()
                .map(IncidentDto::from)
                .toList();
    }

    @Override
    public List<IncidentDto> managerIncident(Long managerId) {
    
        return incidentRepository.findByManagerId(managerId).stream().
        map(IncidentDto::from).toList();
    }

@Override
    @Transactional
    public IncidentDto createIncident(IncidentCreateDto dto, String ownerEmail) {
        User owner = getUserByEmail(ownerEmail);

        Condominium condominium = condominiumRepository.findById(dto.condominiumId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Copropriété introuvable"));

        Incident incident = new Incident();
        incident.setTitle(dto.title());
        incident.setDescription(dto.description());
        incident.setCategory(dto.category());
        incident.setLocation(dto.location());
        incident.setOwner(owner);
        incident.setCondominium(condominium);

        if (dto.priority() != null) {
            incident.setPriority(dto.priority());
        }

        if (dto.lotId() != null) {
            Lot lot = lotRepository.findById(dto.lotId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Lot introuvable"));
            if (!lot.getCondominium().getId().equals(condominium.getId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Ce lot n'appartient pas à cette copropriété");
            }
            incident.setLot(lot);
        }

        return IncidentDto.from(incidentRepository.save(incident));
    }
    
 @Override
    @Transactional
    public IncidentDto incidentHandle(Long incidentId, String managerEmail) {
        User manager = getUserByEmail(managerEmail);

        if (!manager.getRoles().contains(Role.MANAGER)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Seul un gestionnaire peut prendre en charge un incident");
        }

        Incident incident = getIncident(incidentId);

        if (incident.getStatus() == IncidentStatus.RESOLVED
                || incident.getStatus() == IncidentStatus.CLOSED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cet incident est déjà résolu ou clôturé");
        }
        if (incident.getManager() != null
                && !incident.getManager().getId().equals(manager.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cet incident est déjà pris en charge");
        }

        incident.setManager(manager);
        incident.setStatus(IncidentStatus.IN_PROGRESS);

        return IncidentDto.from(incident);   // enregistré automatiquement à la fin de la transaction
    }

    private Incident getIncident(Long id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Incident introuvable : " + id));
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Utilisateur inconnu"));
    }

}
