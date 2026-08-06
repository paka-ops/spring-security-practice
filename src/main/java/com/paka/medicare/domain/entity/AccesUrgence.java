package com.paka.medicare.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant un enregistrement de protocole "Brise-Glace" (Break-Glass / Accès d'Urgence).
 *
 * <p>Permet à un médecin d'accéder exceptionnellement au dossier d'un patient qui ne lui est pas attribué.
 * Vous devrez implémenter un mécanisme de vérification d'accès dynamique (ABAC / @PermissionEvaluator)
 * validant la présence d'un enregistrement actif non expiré dans cette table.
 */
@Entity
@Table(name = "acces_urgence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class AccesUrgence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Utilisateur medecin;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_expiration", nullable = false)
    private LocalDateTime dateExpiration;

    @Column(name = "motif_urgence", nullable = false, length = 1000)
    private String motifUrgence;

    @Column(nullable = false)
    private Boolean actif;

    @Column(nullable = false)
    private Boolean justifie;

    @Column(name = "adresse_ip")
    private String adresseIp;
}
