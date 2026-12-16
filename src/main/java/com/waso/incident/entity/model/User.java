package com.waso.incident.entity.model;

import com.waso.incident.entity.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String surname;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(nullable = false)
    private String password; 

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles",
                     joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Set<Role> roles = new HashSet<>();

    @OneToMany(mappedBy="owner")
    private Set<CondomniumRight> rights = new HashSet<>();

    @OneToMany(mappedBy="manager")
    private Set<Incident> incidentHandled = new HashSet<>();

    @ManyToOne(fetch=FetchType.LAZY, optional = false )
    @JoinColumn(name = "address_id", nullable =false )
    private Address address;

    /*@OneToMany(mappedBy="reporter")
    private Set<Incident> incidentReported = new HashSet<>()*/;
}