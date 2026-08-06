package com.paka.medicare.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Entité représentant les données administratives et démographiques d'un patient.
 */
@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Numéro de Sécurité Sociale (NSS - 15 chiffres, unique).
     */
    @Column(name = "numero_securite_sociale", nullable = false, unique = true, length = 15)
    private String numeroSecuriteSociale;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    @Column(nullable = false)
    private String adresse;

    private String telephone;

    @Column(unique = true)
    private String email;

    /**
     * Médecin traitant ou médecin référent à l'hôpital.
     * Pivot essentiel pour tester l'ABAC : un MEDECIN ne doit pouvoir accéder qu'aux patients
     * dont il est le médecin référent (sauf urgence / Brise-Glace).
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medecin_referent_id")
    private Utilisateur medecinReferent;

    /**
     * Compte utilisateur associé (si le patient possède un accès au portail patient).
     */
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur compteUtilisateur;
}
