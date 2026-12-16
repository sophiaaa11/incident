package com.waso.incident.entity.dto;

import com.waso.incident.entity.model.Address;

public record AddressDto(
        Long id,
        String street,
        String streetNumber,
        String postalCode,
        String city,
        Long condominiumId
) {
    public static AddressDto from(Address a) {
        return new AddressDto(
                a.getId(),
                a.getStreet(),
                a.getStreetNumber(),
                a.getPostalCode(),
                a.getCity(),
                a.getCondominium().getId());
    }
}
