package com.waso.incident.entity.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Reçu à l'inscription. Pas de rôles ici : le service les attribue,
// sinon n'importe qui pourrait s'inscrire avec le rôle ADMIN.
public record UserCreateDto(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 100) String surname,
        @NotBlank @Email String email,
        @Size(max = 20) String phoneNumber,
        @NotBlank @Size(min = 8, max = 72) String password,   // 72 : limite de BCrypt
        @NotNull Long addressId
) {
}
