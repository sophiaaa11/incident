package com.waso.incident.entity.dto;

import com.waso.incident.entity.enums.IncidentCategory;
import com.waso.incident.entity.enums.IncidentPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Reçu pour déclarer un incident. Le déclarant vient de la session,
// le statut vaut REPORTED : le client ne les envoie pas.
public record IncidentCreateDto(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 2000) String description,
        @NotNull IncidentCategory category,
        IncidentPriority priority,          // facultatif : MEDIUM par défaut
        @Size(max = 255) String location,
        Long lotId,                         // vide pour les parties communes
        @NotNull Long condominiumId
) {
}
