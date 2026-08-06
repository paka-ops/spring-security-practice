package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.StatutDossier;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant le Dossier Médical Électronique (DME / EHR) d'un patient.
 */
@Entity
@Table(name = "dossiers_medicaux")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class DossierMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_dossier", nullable = false, unique = true)
    private String numeroDossier;

    @OneToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutDossier statut;

    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateCreation;

    @Column(length = 2000)
    private String antecedents;

    @Column(length = 1000)
    private String allergies;

    @Column(name = "groupe_sanguin")
    private String groupeSanguin;
}
