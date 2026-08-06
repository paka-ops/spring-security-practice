package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant une consultation médicale et ses notes cliniques.
 * Intègre un niveau de confidentialité pour tester le filtrage granulaire par attributs.
 */
@Entity
@Table(name = "consultations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Utilisateur medecin;

    @Column(name = "date_consultation", nullable = false)
    private LocalDateTime dateConsultation;

    @Column(nullable = false)
    private String motif;

    @Column(length = 2000)
    private String diagnostic;

    @Column(length = 4000)
    private String observations;

    @Enumerated(EnumType.STRING)
    @Column(name = "niveau_confidentialite", nullable = false)
    private NiveauConfidentialite niveauConfidentialite;

    @Column(nullable = false)
    private Boolean cloturee;
}
