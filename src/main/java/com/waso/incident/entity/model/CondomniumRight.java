package com.waso.incident.entity.model;

import com.waso.incident.entity.enums.RightType;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "condominium_rights",
       uniqueConstraints = @UniqueConstraint(
               name = "uk_right_owner_lot",
               columnNames = {"owner_id", "lot_id"}))
public class CondomniumRight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ownership_type", nullable = false)
    private RightType ownershipType;

    @NotNull
    @Positive
    @DecimalMax("100.00")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal share;          // en %

    @NotNull
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;


    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lot", nullable = false)
    private Lot lot;
    
}
