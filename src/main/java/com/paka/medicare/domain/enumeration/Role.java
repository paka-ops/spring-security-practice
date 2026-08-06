package com.paka.medicare.domain.enumeration;

/**
 * Les 10 rôles du Système d'Information Hospitalier (SIH) MediCare.
 * Ce riche panel de rôles permet de mettre en pratique des règles de sécurité RBAC, ABAC et SoD avancées.
 */
public enum Role {
    /**
     * Administrateur de l'infrastructure informatique et réseau (gestion des comptes, services, logs techniques).
     */
    ADMIN_IT,

    /**
     * Directeur Médical de l'établissement (supervision globale, statistiques médicales, validation de protocoles à risque).
     */
    DIRECTEUR_MEDICAL,

    /**
     * Médecin Chef de Service / Département (gestion de son service, réaffectations, accès complet aux dossiers de son département).
     */
    MEDECIN_CHEF,

    /**
     * Médecin Praticien (consultation, diagnostic et prescription pour ses patients assignés ou via accès d'urgence).
     */
    MEDECIN,

    /**
     * Infirmier(ère) (saisie de constantes vitales, administration des soins, lecture des dossiers standard de son unité).
     */
    INFIRMIER,

    /**
     * Pharmacien Hospitalier (consultation des prescriptions et délivrance des traitements médicamenteux).
     */
    PHARMACIEN,

    /**
     * Secrétaire Médical(e) / Agent d'Accueil (admissions, identito-vigilance, rendez-vous - sans accès clinique).
     */
    SECRETAIRE_MEDICAL,

    /**
     * Agent de Facturation / Comptable (gestion des factures, remboursements assurance/sécu, paiements - sans accès clinique).
     */
    COMPTABLE_FACTURATION,

    /**
     * Auditeur Qualité & Conformité Santé (accès en lecture seule aux rapports, statistiques et audits anonymisés).
     */
    AUDITEUR_SANTE,

    /**
     * Patient / Usager du SIH (accès exclusif et personnel à son profil, ses rendez-vous, prescriptions et factures).
     */
    PATIENT
}
