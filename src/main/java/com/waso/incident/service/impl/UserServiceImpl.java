package com.waso.incident.service.impl;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.waso.incident.repository.AddressRepository;
import com.waso.incident.entity.dto.UserCreateDto;
import com.waso.incident.entity.dto.UserDto;
import com.waso.incident.entity.enums.Role;
import com.waso.incident.entity.model.Address;
import com.waso.incident.entity.model.User;
import com.waso.incident.repository.UserRepository;
import com.waso.incident.service.UserService;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           AddressRepository addressRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserDto> allUsers() {
        return userRepository.findAll().stream()
                .map(UserDto::from)
                .toList();
    }

    @Override
    public UserDto user(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur introuvable : " + id));
        return UserDto.from(user);
    }

    @Override
    @Transactional
    public UserDto createUser(UserCreateDto dto) {
        String email = dto.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cette adresse email est déjà utilisée");
        }

        Address address = addressRepository.findById(dto.addressId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Adresse introuvable"));

        User user = new User();
        user.setName(dto.name());
        user.setSurname(dto.surname());
        user.setEmail(email);
        user.setPhoneNumber(dto.phoneNumber());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setAddress(address);
        user.getRoles().add(Role.OWNER);   // rôle par défaut à l'inscription

        return UserDto.from(userRepository.save(user));
    }
}
