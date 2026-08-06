package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.Role;
import jakarta.persistence.*;
import lombok.*;

/**
 * Entité représentant un compte utilisateur du SIH (personnel médical, administratif ou compte patient).
 *
 * <p>Note pour le challenge de sécurité : cette entité contient le rôle, le matricule et le mot de passe
 * afin de servir de base à la future authentification et aux règles RBAC/ABAC que vous devrez implémenter.
 */
@Entity
@Table(name = "utilisateurs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Mot de passe (en clair dans les données d'initialisation pour faciliter le test ;
     * à hacher avec BCrypt/Argon2 lors de l'implémentation de la sécurité).
     */
    @Column(name = "mot_de_passe", nullable = false)
    private String motDePasse;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private Boolean actif;

    /**
     * Département d'affectation (pour les médecins, infirmiers, etc.).
     * Permet de tester les contrôles d'accès basés sur les attributs (ABAC - même département).
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departement_id")
    private Departement departement;

    private String telephone;

    @Column(unique = true)
    private String matricule;
}
