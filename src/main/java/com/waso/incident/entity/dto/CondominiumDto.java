package com.waso.incident.entity.dto;

import com.waso.incident.entity.model.Condominium;

import java.util.List;

public record CondominiumDto(
        Long id,
        String name,
        Integer totalQuota,
        CondominiumTypeDto type,        // vide si aucun type n'est défini
        List<AddressDto> addresses
) {
    // À appeler dans une méthode @Transactional (les adresses sont chargées à la demande)
    public static CondominiumDto from(Condominium c) {
        return new CondominiumDto(
                c.getId(),
                c.getName(),
                c.getTotalQuota(),
                c.getCondominium_type() == null
                        ? null
                        : CondominiumTypeDto.from(c.getCondominium_type()),
                c.getAddresses().stream().map(AddressDto::from).toList());
    }
}
