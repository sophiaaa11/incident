package com.waso.incident.entity.dto;

import com.waso.incident.entity.enums.IncidentCategory;
import com.waso.incident.entity.enums.IncidentPriority;
import com.waso.incident.entity.enums.IncidentStatus;
import com.waso.incident.entity.model.Incident;

import java.time.LocalDateTime;

public record IncidentDto(
        Long id,
        String title,
        String description,
        IncidentStatus status,
        IncidentPriority priority,
        IncidentCategory category,
        String location,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime resolvedAt,
        Long ownerId,
        Long managerId,             // vide tant que l'incident n'est pas attribué
        Long lotId,                 // vide si l'incident concerne les parties communes
        Long condominiumId
) {
    public static IncidentDto from(Incident i) {
        return new IncidentDto(
                i.getId(),
                i.getTitle(),
                i.getDescription(),
                i.getStatus(),
                i.getPriority(),
                i.getCategory(),
                i.getLocation(),
                i.getCreatedAt(),
                i.getUpdatedAt(),
                i.getResolvedAt(),
                i.getOwner().getId(),
                i.getManager() == null ? null : i.getManager().getId(),
                i.getLot() == null ? null : i.getLot().getId(),
                i.getCondominium().getId());
    }
}
