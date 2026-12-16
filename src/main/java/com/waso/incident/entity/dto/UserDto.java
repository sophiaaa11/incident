package com.waso.incident.entity.dto;

import com.waso.incident.entity.enums.Role;
import com.waso.incident.entity.model.User;

import java.util.Set;

// Renvoyé par l'API : ne contient jamais le mot de passe
public record UserDto(
        Long id,
        String name,
        String surname,
        String email,
        String phoneNumber,
        Set<Role> roles,
        Long addressId
) {
    public static UserDto from(User u) {
        return new UserDto(
                u.getId(),
                u.getName(),
                u.getSurname(),
                u.getEmail(),
                u.getPhoneNumber(),
                Set.copyOf(u.getRoles()),
                u.getAddress().getId());
    }
}
