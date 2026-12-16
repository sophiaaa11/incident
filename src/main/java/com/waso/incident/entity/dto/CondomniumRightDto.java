package com.waso.incident.entity.dto;

import com.waso.incident.entity.enums.RightType;
import com.waso.incident.entity.model.CondomniumRight;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CondomniumRightDto(
        Long id,
        RightType ownershipType,
        BigDecimal share,           // en %
        LocalDate startDate,
        Long ownerId,
        Long lotId
) {
    public static CondomniumRightDto from(CondomniumRight r) {
        return new CondomniumRightDto(
                r.getId(),
                r.getOwnershipType(),
                r.getShare(),
                r.getStartDate(),
                r.getOwner().getId(),
                r.getLot().getId());
    }
}
