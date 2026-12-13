package com.waso.incident.entity.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String street;

    @NotBlank
    @Column(name = "street_number", nullable = false, length = 10)
    private String streetNumber;

    @NotBlank
    @Column(name = "postal_code", nullable = false, length = 10)
    private String postalCode;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String city;

    @ManyToOne(fetch=FetchType.LAZY, optional = false)
    @JoinColumn(name="condominium_id", nullable=false)
    private Condominium condominium;

    @OneToMany(mappedBy = "address")
    private Set<User> users= new HashSet<>();


}
