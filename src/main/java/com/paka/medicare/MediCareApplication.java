package com.paka.medicare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal de l'application MediCare SIH (Système d'Information Hospitalier).
 *
 * <p>Ce projet constitue un terrain d'application avancé pour la sécurisation Spring Security.
 * Il propose un modèle de domaine hospitalier riche comportant 10 rôles distincts,
 * des exigences de contrôle d'accès basé sur les rôles (RBAC), sur les attributs (ABAC),
 * de ségrégation des tâches (SoD) et de gestion d'accès d'urgence ("Break-Glass").
 *
 * <p>Conformément aux exigences du projet, aucun code ni configuration de sécurité,
 * et aucun gestionnaire d'exceptions (@ControllerAdvice / @ExceptionHandler), n'ont été pré-implémentés.
 */
@SpringBootApplication
public class MediCareApplication {

    public static void main(String[] args) {
        SpringApplication.run(MediCareApplication.class, args);
    }
}
