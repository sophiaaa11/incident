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
@Table(name = "lots",
       uniqueConstraints = @UniqueConstraint(
               columnNames = {"condominium_id", "reference"}))
public class Lot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 30)
    private String reference;      // ex. « A1 », « CAVE-3 »

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LotType type;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer quota;         // quotités, ex. 220 sur 1000

    private Integer floor;         // -1 pour le sous-sol

    @Positive
    @Column(precision = 8, scale = 2)
    private BigDecimal area;       // en m²

    private String description;

    @OneToMany(mappedBy="lot")
    private Set<CondomniumRight> rights = new HashSet<>();
    

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "condominium_id", nullable = false, updatable = false)
    private Condominium condominium;

    @OneToMany(mappedBy="accessory")
    private Set<Lot> accessories = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = true)
    private Lot accessory;


}
