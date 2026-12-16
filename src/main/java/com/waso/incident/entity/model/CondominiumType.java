package com.waso.incident.entity.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table
public class CondominiumType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, unique = true, length = 50)
    private String name;          // ex. « Residential », « Mixed »

    @Size(max = 255)
    private String description;

    @OneToMany(mappedBy="condominium_type")
    private Set<Condominium> condominiums = new HashSet<>();
}
