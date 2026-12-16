package com.waso.incident.entity.dto;

import com.waso.incident.entity.enums.LotType;
import com.waso.incident.entity.model.Lot;

import java.math.BigDecimal;

public record LotDto(
        Long id,
        String reference,
        LotType type,
        Integer quota,
        Integer floor,
        BigDecimal area,
        String description,
        Long condominiumId,
        Long mainLotId              // vide si ce lot n'est l'accessoire d'aucun autre
) {
    public static LotDto from(Lot l) {
        return new LotDto(
                l.getId(),
                l.getReference(),
                l.getType(),
                l.getQuota(),
                l.getFloor(),
                l.getArea(),
                l.getDescription(),
                l.getCondominium().getId(),
                l.getAccessory() == null ? null : l.getAccessory().getId());
    }
}
