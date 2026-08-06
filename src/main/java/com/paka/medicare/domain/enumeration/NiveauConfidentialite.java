package com.paka.medicare.domain.enumeration;

/**
 * Niveau de confidentialité applicable à une consultation ou un acte médical.
 * Permet de tester des règles de filtrage ABAC / sécurité par champ ou par catégorie.
 */
public enum NiveauConfidentialite {
    /**
     * Accessible aux équipes soignantes du département (médecins, infirmiers).
     */
    STANDARD,

    /**
     * Accessible uniquement aux médecins directement référents et chefs de service.
     */
    STRICT_CONFIDENTIEL,

    /**
     * Accessible uniquement aux médecins psychiatres et au praticien responsable.
     */
    PSYCHIATRIE,

    /**
     * Données anonymisées pour statistiques ou audit.
     */
    ANONYMISE
}
