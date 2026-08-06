package com.paka.medicare.domain.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entité représentant une ligne de médicament dans une prescription.
 */
@Entity
@Table(name = "lignes_prescription")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class LignePrescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @Column(name = "nom_medicament", nullable = false)
    private String nomMedicament;

    @Column(nullable = false)
    private String dosage;

    @Column(nullable = false)
    private String frequence;

    @Column(name = "duree_jours", nullable = false)
    private Integer dureeJours;

    @Column(nullable = false)
    private Boolean delivree;
}
