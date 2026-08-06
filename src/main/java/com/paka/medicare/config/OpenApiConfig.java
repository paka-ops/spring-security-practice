package com.paka.medicare.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration OpenAPI pour générer la documentation interactive Swagger UI.
 * Accessible à l'adresse /swagger-ui.html
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mediCareOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MediCare SIH - API REST Hospitalière (Pratique Spring Security)")
                        .description("API REST d'un Système d'Information Hospitalier (SIH) complet conçu comme projet de challenge pour l'apprentissage et la maîtrise de Spring Security.\n\n"
                                + "### 🎯 Objectif du Projet\n"
                                + "Mettre en œuvre une politique de sécurité industrielle sur un domaine métier complexe comprenant **10 rôles**.\n\n"
                                + "### 🔐 Exigences de Sécurité à Implémenter (Challenge)\n"
                                + "- **10 Rôles** : ADMIN_IT, DIRECTEUR_MEDICAL, MEDECIN_CHEF, MEDECIN, INFIRMIER, PHARMACIEN, SECRETAIRE_MEDICAL, COMPTABLE_FACTURATION, AUDITEUR_SANTE, PATIENT.\n"
                                + "- **RBAC** : Autorisations strictes par rôle sur les ressources administratives, médicales et financières.\n"
                                + "- **ABAC (Propriété des données)** : Un médecin ne doit accéder qu'aux dossiers de ses patients ou de son département ; un patient uniquement aux siens.\n"
                                + "- **SoD (Ségrégation des tâches)** : Le prescripteur ne peut pas délivrer le médicament ; l'agent d'accueil ne peut pas lire les diagnostics.\n"
                                + "- **Protocole Brise-Glace (Break-Glass)** : Accès d'urgence exceptionnel sous condition d'enregistrement d'une demande active (`AccesUrgence`).\n\n"
                                + "*Rappel : Conformément au cahier des charges, aucun code de sécurité ni de gestion globale d'exceptions n'est inclus.*")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Paka Ops")
                                .email("contact@paka-ops.io"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}
