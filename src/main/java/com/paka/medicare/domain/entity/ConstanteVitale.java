package com.paka.medicare.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant une prise de constantes vitales effectuée par l'équipe soignante (infirmiers, médecins).
 */
@Entity
@Table(name = "constantes_vitales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class ConstanteVitale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "infirmier_id", nullable = false)
    private Utilisateur infirmier;

    @Column(name = "date_prise", nullable = false)
    private LocalDateTime datePrise;

    @Column(name = "tension_arterielle")
    private String tensionArterielle;

    @Column(name = "frequence_cardiaque")
    private Integer frequenceCardiaque;

    private Double temperature;

    @Column(name = "saturation_oxygene")
    private Integer saturationOxygene;

    @Column(name = "poids_kg")
    private Double poidsKg;

    private String remarques;
}
