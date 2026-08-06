package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.StatutPrescription;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une ordonnance / prescription médicamenteuse.
 * Idéal pour tester la Ségrégation des Tâches (SoD) : le prescripteur et le validateur/délivreur
 * ne doivent en aucun cas être le même utilisateur.
 */
@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "medecin_prescripteur_id", nullable = false)
    private Utilisateur medecinPrescripteur;

    @Column(name = "date_prescription", nullable = false)
    private LocalDateTime datePrescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutPrescription statut;

    private String observations;

    /**
     * Pharmacien ayant délivré les médicaments.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pharmacien_validateur_id")
    private Utilisateur pharmacienValidateur;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<LignePrescription> lignes = new ArrayList<>();
}
