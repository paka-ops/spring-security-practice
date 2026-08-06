# 🏥 MediCare SIH — Projet API REST Spring Boot pour la Maîtrise Avancée de Spring Security

Welcome to **MediCare Enterprise (Système d'Information Hospitalier - SIH)** !  
Ce projet a été conçu sur mesure pour être un **terrain de jeu exigeant et réaliste** vous permettant de vous **surpasser** dans la maîtrise de **Spring Security** (RBAC, ABAC, Ségrégation des Tâches, Protocole Brise-Glace et filtrage par champ).

> ⚠️ **RESPECT STRUCTURAL DES EXIGENCES :**  
> Conformément à vos instructions strictes :  
> 1. **Aucune ligne de code liée à la sécurité** n'a été implémentée dans le projet (pas de `SecurityConfig`, pas d'annotation `@PreAuthorize`/`@Secured`, pas de dépendance `spring-boot-starter-security` active dans `pom.xml`).  
> 2. **Aucune gestion d'exception (`@ControllerAdvice` / `@ExceptionHandler`)** n'est présente dans le projet. Vous avez **carte blanche totale** pour implémenter votre propre architecture de gestion d'erreurs (RFC 7807, réponses personnalisées pour `AccessDeniedException`, `AuthenticationException`, etc.).

---

## 🌟 Pourquoi le Domaine Hospitalier (SIH) ?

Dans les systèmes de santé modernes, la sécurité des données n'est pas qu'une question de rôles simples : elle touche à la vie privée médicale, aux responsabilités pénales et à la sécurité des soins.  
Ce domaine rassemble **10 rôles aux privilèges radicalement différents**, des règles d'**appartenance (ABAC)**, de la **ségrégation de tâches (SoD)** et des situations de contournement légitime en cas de pronostic vital (**Protocole Brise-Glace / Break-Glass**).

---

## 👥 Les 10 Rôles du Domaine (Enum `Role`)

| Rôle | Nom / Fonction | Description Métier | Niveau d'Accès Clinique | Niveau d'Accès Administratif / Financier |
|---|---|---|---|---|
| `ADMIN_IT` | Administrateur Système | Gère l'infrastructure, les départements et l'annuaire des utilisateurs. | ❌ **Interdit** (Aucun accès aux diagnostics/consultations) | ✅ Administration technique complète |
| `DIRECTEUR_MEDICAL` | Directeur Médical | Supervision globale des protocoles et statistiques de l'établissement. | ⚠️ Lecture statistique / anonymisée | ✅ Supervision des départements |
| `MEDECIN_CHEF` | Médecin Chef de Service | Gère les dossiers et équipes de son département hospitalier. | ✅ Accès complet aux dossiers de **son département** | ⚠️ Gestion de l'unité |
| `MEDECIN` | Médecin Praticien | Consulte, diagnostique et prescrit des traitements pour ses patients. | ✅ Accès aux patients **assignés** ou de **son service** | ❌ Interdit sur facturation |
| `INFIRMIER` | Infirmier(ère) | Saisie de constantes vitales, administration des soins. | ⚠️ Lecture dossier standard, saisie des constantes | ❌ Interdit sur facturation |
| `PHARMACIEN` | Pharmacien Hospitalier | Contrôle et délivrance des ordonnances. | ⚠️ Uniquement lecture **Prescriptions** | ❌ Interdit sur diagnostic/facturation |
| `SECRETAIRE_MEDICAL` | Secrétaire Médicale / Accueil | Accueil, identito-vigilance, admissions et rendez-vous. | ❌ **Interdit** (Aucune donnée médicale/diagnostic) | ✅ Gestion administrative patient & admissions |
| `COMPTABLE_FACTURATION` | Agent de Facturation | Comptabilité, factures, encaissements et remboursements. | ❌ **Interdit** (Aucune donnée médicale/diagnostic) | ✅ Gestion financière complète |
| `AUDITEUR_SANTE` | Auditeur Qualité & Conformité | Contrôle des accès et statistiques de conformité. | ⚠️ Lecture anonymisée / audit de sécurité | ⚠️ Lecture seule d'audit |
| `PATIENT` | Patient / Usager du SIH | Accès au portail patient personnel. | ⚠️ **Uniquement son propre dossier** | ⚠️ **Uniquement ses propres rendez-vous/factures** |

---

## 🎯 Les 6 Défis de Sécurisation (Pour Vous Surpasser !)

Voici la feuille de route des défis que vous devrez résoudre en ajoutant Spring Security à ce projet :

### 1️⃣ Défi RBAC (Role-Based Access Control) : L'Étanchéité Métier
* **Objectif :** Implémenter une matrice stricte d'accès aux endpoints.
* **Exemple de contrainte :**  
  * Les rôles `SECRETAIRE_MEDICAL`, `COMPTABLE_FACTURATION` et `ADMIN_IT` ne doivent **en aucun cas** pouvoir exécuter de requête `GET` sur `/api/v1/consultations` ou `/api/v1/examens-medicaux`.
  * Seul `COMPTABLE_FACTURATION` (et `PATIENT` pour lui-même) peut accéder à `/api/v1/facturation/**`.

### 2️⃣ Défi ABAC (Attribute-Based Access Control / Propriété Horizontale)
* **Objectif :** Empêcher qu'un utilisateur authentifié avec un rôle valide puisse accéder aux données d'un autre utilisateur au même niveau de privilège.
* **Exemples à sécuriser :**
  * **Patient :** Un `PATIENT` ne doit pouvoir appeler `GET /api/v1/dossiers-medicaux/{id}` que si ce dossier lui appartient (`dossier.patient.compteUtilisateur.email == authentication.name`).
  * **Médecin :** Un `MEDECIN` ne doit pouvoir appeler `PUT /api/v1/consultations/{id}` que s'il est l'auteur de la consultation ou le médecin référent du patient (`patient.medecinReferent.id == currentUser.id`).

### 3️⃣ Défi SoD (Ségrégation des Tâches / Segregation of Duties)
* **Objectif :** Empêcher un conflit d'intérêt de sécurité.
* **Exemple à sécuriser (`PATCH /api/v1/prescriptions/{id}/delivrer`) :**  
  * L'utilisateur qui délivre le médicament (`Role.PHARMACIEN`) **ne doit jamais être la même personne** qui l'a prescrit, même si l'utilisateur possède plusieurs rôles (ex: médecin et pharmacien).

### 4️⃣ Défi "Brise-Glace" (Break-Glass / Accès d'Urgence Exceptionnel)
* **Objectif :** Implémenter une politique de sécurité dynamique capable d'autoriser une dérogation légitime.
* **Scénario :** Un patient arrive inanimé aux Urgences. Le Dr. Bernard (`MEDECIN` aux urgences) n'est pas le médecin référent de Jean Dupont.
* **Votre mission :**
  * Grâce à l'entité `AccesUrgence` et au service `AccesUrgenceService.isEmergencyAccessActive(medecinId, patientId)`, créez un `@PermissionEvaluator` ou une règle `AuthorizationManager` qui :
    1. Vérifie si le médecin est assigné au patient → *Accès accordé*.
    2. Sinon, vérifie dans `AccesUrgence` s'il existe une demande d'urgence active pour ce médecin sur ce patient → *Accès accordé à titre dérogatoire*.
    3. Sinon → *Rejet (`AccessDeniedException`)*.

### 5️⃣ Défi Filtrage par Niveau de Confidentialité (Field-Level Security)
* **Objectif :** Gérer des restrictions à l'intérieur même d'une ressource autorisée.
* **Scénario :** L'entité `Consultation` comporte un champ `NiveauConfidentialite` (`STANDARD`, `STRICT_CONFIDENTIEL`, `PSYCHIATRIE`).
* **Votre mission :**  
  * Une consultation marquée `PSYCHIATRIE` ne doit être retournée qu'au médecin l'ayant créée ou au médecin psychiatre responsable du service, même si un autre médecin du département consulte le dossier.

### 6️⃣ Défi Architecture d'Exception & RFC 7807
* **Objectif :** Concevoir votre propre gestionnaire global d'exceptions (puisqu'aucun n'est pré-codé).
* **Votre mission :**  
  * Implémenter une classe `@ControllerAdvice` gérant :
    * Les erreurs d'authentification (`AuthenticationException` → `401 Unauthorized`).
    * Les erreurs d'accès refusé (`AccessDeniedException` → `403 Forbidden`).
    * Les erreurs métier (`EntityNotFoundException` → `404 Not Found`).
    * Les erreurs de validation (`MethodArgumentNotValidException` → `400 Bad Request`).

---

## 🚀 Structure Technologique & Endpoints API

### Technologies utilisées
* **Java 17** & **Spring Boot 3.3.2**
* **Spring Data JPA** & **Base de données H2 en mémoire**
* **Springdoc OpenAPI / Swagger UI**
* **Validation Jakarta (Bean Validation)**
* **Architecture multicouche clean :** `Entity` → `Repository` → `DTO` → `Mapper` → `Service` → `Controller`

### Les 12 Endpoints Principaux de l'API (`/api/v1/...`)
1. `/api/v1/departements` : Services hospitaliers (Cardiologie, Urgences, etc.)
2. `/api/v1/utilisateurs` : Annuaire et gestion des comptes utilisateurs (10 rôles)
3. `/api/v1/patients` : Fiches administratives des patients
4. `/api/v1/dossiers-medicaux` : Dossiers Médicaux Électroniques (DME)
5. `/api/v1/consultations` : Actes cliniques et diagnostics (Confidentialité)
6. `/api/v1/prescriptions` : Ordonnances et délivrance en pharmacie (SoD)
7. `/api/v1/examens-medicaux` : Prescriptions et résultats de laboratoire
8. `/api/v1/constantes-vitales` : Relevés de constantes de soins
9. `/api/v1/admissions` : Hospitalisations et gestion des chambres
10. `/api/v1/rendez-vous` : Agenda et rendez-vous patients/médecins
11. `/api/v1/facturation` : Factures (`/factures`) et règlements (`/paiements`)
12. `/api/v1/acces-urgence` : Déclaration et vérification Brise-Glace

---

## 🧪 Comptes de Test Pré-chargés au Démarrage (`DataInitializer`)

Au lancement, la base est automatiquement initialisée avec 12 comptes représentatifs de tous les rôles, 2 patients réels (Jean Dupont et Marie Durand), des dossiers, des consultations, des ordonnances, des factures et une déclaration d'accès d'urgence active.

| ID | Email | Mot de passe (en clair) | Rôle (`Role`) | Description du Compte |
|---|---|---|---|---|
| 1 | `admin@medicare.fr` | `Admin1234!` | `ADMIN_IT` | Admin Système IT & Réseau |
| 2 | `dr.morel@medicare.fr` | `Morel1234!` | `DIRECTEUR_MEDICAL` | Directeur Médical de l'hôpital |
| 3 | `dr.martin@medicare.fr` | `Martin1234!` | `MEDECIN_CHEF` | Chef de Service Cardiologie (Référent Dupont) |
| 4 | `dr.dubois@medicare.fr` | `Dubois1234!` | `MEDECIN` | Médecin Cardiologue (Référent Durand) |
| 5 | `dr.bernard@medicare.fr` | `Bernard1234!` | `MEDECIN` | Médecin des Urgences (Accès Brise-Glace) |
| 6 | `infirmiere.claire@medicare.fr` | `Claire1234!` | `INFIRMIER` | Infirmière en Cardiologie |
| 7 | `pharmacien.luc@medicare.fr` | `Pharma1234!` | `PHARMACIEN` | Pharmacien Hospitalier |
| 8 | `secretaire.sophie@medicare.fr` | `Secret1234!` | `SECRETAIRE_MEDICAL` | Secrétaire Médicale d'Accueil |
| 9 | `comptable.marc@medicare.fr` | `Compta1234!` | `COMPTABLE_FACTURATION` | Agent de Comptabilité & Facturation |
| 10 | `auditeur.leroy@medicare.fr` | `Audit1234!` | `AUDITEUR_SANTE` | Auditeur Qualité & Conformité |
| 11 | `patient.dupont@medicare.fr` | `Dupont1234!` | `PATIENT` | Compte Patient de Jean Dupont (ID Patient: 1) |
| 12 | `patient.durand@medicare.fr` | `Durand1234!` | `PATIENT` | Compte Patient de Marie Durand (ID Patient: 2) |

---

## 🛠️ Démarrage et Utilisation

### 1. Compiler et lancer l'application
```bash
mvn clean spring-boot:run
```

### 2. Accéder à la documentation interactive Swagger UI
Ouvrez votre navigateur sur :  
👉 **http://localhost:8080/swagger-ui.html**  
Vous pouvez y tester toutes les routes REST et voir les schémas DTO.

### 3. Accéder à la console H2 (base de données en mémoire)
* **URL :** **http://localhost:8080/h2-console**
* **JDBC URL :** `jdbc:h2:mem:medicaredb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
* **Username :** `sa`
* **Password :** *(vide)*

---

## 💡 Conseils pour Démarrer Votre Implémentation Spring Security

1. **Activez Spring Security dans `pom.xml` :** Décommentez les dépendances `spring-boot-starter-security` dans `pom.xml`.
2. **Créez une entité ou un service d'authentification :** Utilisez `UtilisateurService` / `UtilisateurRepository` pour charger un compte par email (`UserDetailsService`).
3. **Implémentez un filtre JWT ou une authentification de session :** Selon votre préférence d'architecture REST.
4. **Configurez votre `SecurityFilterChain` :** Définissez les règles RBAC au niveau des chemins ou activez la sécurité par annotations `@EnableMethodSecurity`.
5. **Développez un `PermissionEvaluator` personnalisé :** Utilisez `AccesUrgenceService.isEmergencyAccessActive(medecinId, patientId)` pour gérer le challenge du protocole "Brise-Glace" !

*Bon courage pour votre défi de sécurisation ! Dépassez-vous !*
