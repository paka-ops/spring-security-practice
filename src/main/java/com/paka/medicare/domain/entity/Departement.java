package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.SpecialiteMedicale;
import jakarta.persistence.*;
import lombok.*;

/**
 * Entité représentant un département ou service de l'hôpital (ex: Cardiologie, Urgences).
 */
@Entity
@Table(name = "departements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SpecialiteMedicale specialite;

    @Column(nullable = false)
    private String batiment;

    private String description;

    @Column(name = "capacite_lits")
    private Integer capaciteLits;
}
