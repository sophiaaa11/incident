package com.waso.incident.entity.model;

import com.waso.incident.entity.enums.Role;
import com.waso.incident.entity.enums.LotType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table
public class Condominium {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String name;   

    @NotNull
    @Positive
    @Column(name = "total_quota", nullable = false)
    private Integer totalQuota = 1000;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "condominium_type_id", nullable = true)
    private CondominiumType condominium_type; 

    @OneToMany(mappedBy="condominium")
    private Set<Incident> incidents = new HashSet<>();

    
    @OneToMany(mappedBy = "condominium",
        cascade = CascadeType.ALL,
        orphanRemoval = true)
    private Set<Lot> lots = new HashSet<>();

   @OneToMany(mappedBy = "condominium",
           cascade = CascadeType.ALL,
           orphanRemoval = true)
    private Set<Address> addresses = new HashSet<>();
    
}
