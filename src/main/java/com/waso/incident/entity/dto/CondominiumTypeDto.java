package com.waso.incident.entity.dto;

import com.waso.incident.entity.model.CondominiumType;

public record CondominiumTypeDto(
        Long id,
        String name,
        String description
) {
    public static CondominiumTypeDto from(CondominiumType t) {
        return new CondominiumTypeDto(t.getId(), t.getName(), t.getDescription());
    }
}
