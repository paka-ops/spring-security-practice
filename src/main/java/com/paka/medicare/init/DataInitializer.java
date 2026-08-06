package com.paka.medicare.init;

import com.paka.medicare.domain.entity.*;
import com.paka.medicare.domain.enumeration.*;
import com.paka.medicare.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Initialiseur de base de données générant un ensemble riche et réaliste de données hospitalières.
 *
 * <p>Ce jeu de données couvre les 10 rôles du cahier des charges et permet de tester
 * immédiatement l'API via Swagger UI ou un client HTTP sans saisie manuelle préalable.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final DepartementRepository departementRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PatientRepository patientRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final ConsultationRepository consultationRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final ExamenMedicalRepository examenMedicalRepository;
    private final ConstanteVitaleRepository constanteVitaleRepository;
    private final AdmissionRepository admissionRepository;
    private final RendezVousRepository rendezVousRepository;
    private final FactureRepository factureRepository;
    private final PaiementRepository paiementRepository;
    private final AccesUrgenceRepository accesUrgenceRepository;

    @Override
    public void run(String... args) {
        if (departementRepository.count() > 0) {
            log.info("Base de données déjà initialisée.");
            return;
        }
        log.info("=== Initialisation du jeu de données hospitalier MediCare SIH ===");

        // 1. Création des Départements
        Departement cardio = departementRepository.save(Departement.builder()
                .nom("Cardiologie et Chirurgie Vasculaire")
                .specialite(SpecialiteMedicale.CARDIOLOGIE)
                .batiment("Bâtiment A - 3ème étage")
                .description("Prise en charge des pathologies cardiaques et vasculaires")
                .capaciteLits(45)
                .build());

        Departement urgences = departementRepository.save(Departement.builder()
                .nom("Urgences Générales et Réanimation")
                .specialite(SpecialiteMedicale.URGENCES)
                .batiment("Bâtiment B - Rez-de-chaussée")
                .description("Service d'accueil des urgences 24h/24 et 7j/7")
                .capaciteLits(30)
                .build());

        Departement pediatrie = departementRepository.save(Departement.builder()
                .nom("Pédiatrie et Néonatologie")
                .specialite(SpecialiteMedicale.PEDIATRIE)
                .batiment("Bâtiment C - 1er étage")
                .description("Soins de santé pédiatriques et accueil des nourrissons")
                .capaciteLits(25)
                .build());

        Departement administration = departementRepository.save(Departement.builder()
                .nom("Administration IT & Gestion Financière")
                .specialite(SpecialiteMedicale.ADMINISTRATION)
                .batiment("Bâtiment Central")
                .description("Direction, informatique et comptabilité hospitalière")
                .capaciteLits(0)
                .build());

        // 2. Création des 12 Utilisateurs couvrant les 10 Rôles
        Utilisateur adminIt = utilisateurRepository.save(Utilisateur.builder()
                .email("admin@medicare.fr")
                .motDePasse("Admin1234!")
                .nom("ROUSSEAU")
                .prenom("Alain")
                .role(Role.ADMIN_IT)
                .actif(true)
                .departement(administration)
                .telephone("0140000001")
                .matricule("IT-001")
                .build());

        Utilisateur directeurMedical = utilisateurRepository.save(Utilisateur.builder()
                .email("dr.morel@medicare.fr")
                .motDePasse("Morel1234!")
                .nom("MOREL")
                .prenom("Élisabeth")
                .role(Role.DIRECTEUR_MEDICAL)
                .actif(true)
                .departement(administration)
                .telephone("0140000002")
                .matricule("DM-001")
                .build());

        Utilisateur medecinChefCardio = utilisateurRepository.save(Utilisateur.builder()
                .email("dr.martin@medicare.fr")
                .motDePasse("Martin1234!")
                .nom("MARTIN")
                .prenom("Pierre")
                .role(Role.MEDECIN_CHEF)
                .actif(true)
                .departement(cardio)
                .telephone("0140000003")
                .matricule("MED-001")
                .build());

        Utilisateur medecinCardio = utilisateurRepository.save(Utilisateur.builder()
                .email("dr.dubois@medicare.fr")
                .motDePasse("Dubois1234!")
                .nom("DUBOIS")
                .prenom("Sophie")
                .role(Role.MEDECIN)
                .actif(true)
                .departement(cardio)
                .telephone("0140000004")
                .matricule("MED-002")
                .build());

        Utilisateur medecinUrgences = utilisateurRepository.save(Utilisateur.builder()
                .email("dr.bernard@medicare.fr")
                .motDePasse("Bernard1234!")
                .nom("BERNARD")
                .prenom("Luc")
                .role(Role.MEDECIN)
                .actif(true)
                .departement(urgences)
                .telephone("0140000005")
                .matricule("MED-003")
                .build());

        Utilisateur infirmiere = utilisateurRepository.save(Utilisateur.builder()
                .email("infirmiere.claire@medicare.fr")
                .motDePasse("Claire1234!")
                .nom("PETIT")
                .prenom("Claire")
                .role(Role.INFIRMIER)
                .actif(true)
                .departement(cardio)
                .telephone("0140000006")
                .matricule("INF-001")
                .build());

        Utilisateur pharmacien = utilisateurRepository.save(Utilisateur.builder()
                .email("pharmacien.luc@medicare.fr")
                .motDePasse("Pharma1234!")
                .nom("LEROY")
                .prenom("Gabriel")
                .role(Role.PHARMACIEN)
                .actif(true)
                .departement(administration)
                .telephone("0140000007")
                .matricule("PHA-001")
                .build());

        Utilisateur secretaire = utilisateurRepository.save(Utilisateur.builder()
                .email("secretaire.sophie@medicare.fr")
                .motDePasse("Secret1234!")
                .nom("FOURNIER")
                .prenom("Sophie")
                .role(Role.SECRETAIRE_MEDICAL)
                .actif(true)
                .departement(cardio)
                .telephone("0140000008")
                .matricule("SEC-001")
                .build());

        Utilisateur comptable = utilisateurRepository.save(Utilisateur.builder()
                .email("comptable.marc@medicare.fr")
                .motDePasse("Compta1234!")
                .nom("GIRARD")
                .prenom("Marc")
                .role(Role.COMPTABLE_FACTURATION)
                .actif(true)
                .departement(administration)
                .telephone("0140000009")
                .matricule("COM-001")
                .build());

        Utilisateur auditeur = utilisateurRepository.save(Utilisateur.builder()
                .email("auditeur.leroy@medicare.fr")
                .motDePasse("Audit1234!")
                .nom("BONNET")
                .prenom("Julien")
                .role(Role.AUDITEUR_SANTE)
                .actif(true)
                .departement(administration)
                .telephone("0140000010")
                .matricule("AUD-001")
                .build());

        Utilisateur patientUser1 = utilisateurRepository.save(Utilisateur.builder()
                .email("patient.dupont@medicare.fr")
                .motDePasse("Dupont1234!")
                .nom("DUPONT")
                .prenom("Jean")
                .role(Role.PATIENT)
                .actif(true)
                .departement(cardio)
                .telephone("0601020304")
                .matricule("PAT-001")
                .build());

        Utilisateur patientUser2 = utilisateurRepository.save(Utilisateur.builder()
                .email("patient.durand@medicare.fr")
                .motDePasse("Durand1234!")
                .nom("DURAND")
                .prenom("Marie")
                .role(Role.PATIENT)
                .actif(true)
                .departement(cardio)
                .telephone("0605060708")
                .matricule("PAT-002")
                .build());

        // 3. Création des 2 Patients
        Patient patientDupont = patientRepository.save(Patient.builder()
                .numeroSecuriteSociale("185057512345678")
                .nom("DUPONT")
                .prenom("Jean")
                .dateNaissance(LocalDate.of(1985, 5, 12))
                .adresse("10 Rue de la Victoire, 75009 Paris")
                .telephone("0601020304")
                .email("patient.dupont@medicare.fr")
                .medecinReferent(medecinChefCardio)
                .compteUtilisateur(patientUser1)
                .build());

        Patient patientDurand = patientRepository.save(Patient.builder()
                .numeroSecuriteSociale("290047587654321")
                .nom("DURAND")
                .prenom("Marie")
                .dateNaissance(LocalDate.of(1990, 4, 25))
                .adresse("25 Avenue Jean Jaurès, 69007 Lyon")
                .telephone("0605060708")
                .email("patient.durand@medicare.fr")
                .medecinReferent(medecinCardio)
                .compteUtilisateur(patientUser2)
                .build());

        // 4. Création des 2 Dossiers Médicaux
        DossierMedical dossierDupont = dossierMedicalRepository.save(DossierMedical.builder()
                .numeroDossier("DME-2026-0001")
                .patient(patientDupont)
                .statut(StatutDossier.ACTIF)
                .dateCreation(LocalDateTime.now().minusDays(10))
                .antecedents("Hypertension artérielle légère, appendicectomie en 2012")
                .allergies("Pénicilline")
                .groupeSanguin("O+")
                .build());

        DossierMedical dossierDurand = dossierMedicalRepository.save(DossierMedical.builder()
                .numeroDossier("DME-2026-0002")
                .patient(patientDurand)
                .statut(StatutDossier.ACTIF)
                .dateCreation(LocalDateTime.now().minusDays(5))
                .antecedents("Asthme modéré")
                .allergies("Aucune")
                .groupeSanguin("A+")
                .build());

        // 5. Création des Consultations
        consultationRepository.save(Consultation.builder()
                .dossierMedical(dossierDupont)
                .medecin(medecinChefCardio)
                .dateConsultation(LocalDateTime.now().minusDays(8))
                .motif("Douleurs thoraciques d'effort")
                .diagnostic("Angine de poitrine stable")
                .observations("ECG satisfaisant, épreuve d'effort prescrite.")
                .niveauConfidentialite(NiveauConfidentialite.STANDARD)
                .cloturee(true)
                .build());

        consultationRepository.save(Consultation.builder()
                .dossierMedical(dossierDupont)
                .medecin(medecinChefCardio)
                .dateConsultation(LocalDateTime.now().minusDays(2))
                .motif("Suivi de tolérance au traitement bêtabloquant")
                .diagnostic("Bonne tolérance clinique, fréquence cardiaque au repos 62 bpm")
                .observations("Notes réservées au médecin référent et chef de service.")
                .niveauConfidentialite(NiveauConfidentialite.STRICT_CONFIDENTIEL)
                .cloturee(true)
                .build());

        consultationRepository.save(Consultation.builder()
                .dossierMedical(dossierDurand)
                .medecin(medecinCardio)
                .dateConsultation(LocalDateTime.now().minusDays(3))
                .motif("Palpitations épisodiques")
                .diagnostic("Extrasystoles supraventriculaires bénignes")
                .observations("Repos conseillé, réduction de la consommation de caféine.")
                .niveauConfidentialite(NiveauConfidentialite.STANDARD)
                .cloturee(true)
                .build());

        // 6. Création des Prescriptions (SoD)
        Prescription prescDupont = Prescription.builder()
                .dossierMedical(dossierDupont)
                .medecinPrescripteur(medecinChefCardio)
                .datePrescription(LocalDateTime.now().minusDays(2))
                .statut(StatutPrescription.EN_ATTENTE_DELIVRANCE)
                .observations("À prendre au cours du petit déjeuner")
                .build();
        prescDupont.setLignes(List.of(
                LignePrescription.builder()
                        .prescription(prescDupont)
                        .nomMedicament("Bisoprolol")
                        .dosage("2.5 mg")
                        .frequence("1 fois par jour")
                        .dureeJours(30)
                        .delivree(false)
                        .build(),
                LignePrescription.builder()
                        .prescription(prescDupont)
                        .nomMedicament("Aspirine Proposée")
                        .dosage("75 mg")
                        .frequence("1 fois par jour")
                        .dureeJours(30)
                        .delivree(false)
                        .build()
        ));
        prescriptionRepository.save(prescDupont);

        Prescription prescDurand = Prescription.builder()
                .dossierMedical(dossierDurand)
                .medecinPrescripteur(medecinCardio)
                .datePrescription(LocalDateTime.now().minusDays(3))
                .statut(StatutPrescription.DELIVREE)
                .observations("Traitement court d'appoint")
                .pharmacienValidateur(pharmacien)
                .build();
        prescDurand.setLignes(List.of(
                LignePrescription.builder()
                        .prescription(prescDurand)
                        .nomMedicament("Magnésium B6")
                        .dosage("300 mg")
                        .frequence("2 fois par jour")
                        .dureeJours(15)
                        .delivree(true)
                        .build()
        ));
        prescriptionRepository.save(prescDurand);

        // 7. Création des Examens Médicaux
        examenMedicalRepository.save(ExamenMedical.builder()
                .dossierMedical(dossierDupont)
                .typeExamen(TypeExamen.ELECTROCARDIOGRAMME)
                .nomExamen("ECG d'effort sur tapis roulant")
                .medecinDemandeur(medecinChefCardio)
                .dateDemande(LocalDateTime.now().minusDays(7))
                .dateResultat(LocalDateTime.now().minusDays(6))
                .statut(StatutExamen.VALIDE_PAR_MEDECIN)
                .resultat("Absence de signe d'ischémie à 85% de la fréquence maximale théorique.")
                .commentaires("Test négatif, rassurant.")
                .build());

        examenMedicalRepository.save(ExamenMedical.builder()
                .dossierMedical(dossierDurand)
                .typeExamen(TypeExamen.ANALYSE_SANGUINE)
                .nomExamen("Bilan thyroïdien TSH - T4")
                .medecinDemandeur(medecinCardio)
                .dateDemande(LocalDateTime.now().minusDays(3))
                .statut(StatutExamen.PRESCRIT)
                .commentaires("Recherche de dysthyroïdie associée aux palpitations.")
                .build());

        // 8. Création des Constantes Vitales
        constanteVitaleRepository.save(ConstanteVitale.builder()
                .dossierMedical(dossierDupont)
                .infirmier(infirmiere)
                .datePrise(LocalDateTime.now().minusHours(12))
                .tensionArterielle("125/80")
                .frequenceCardiaque(64)
                .temperature(36.7)
                .saturationOxygene(99)
                .poidsKg(78.5)
                .remarques("Patient calme et reposé")
                .build());

        constanteVitaleRepository.save(ConstanteVitale.builder()
                .dossierMedical(dossierDurand)
                .infirmier(infirmiere)
                .datePrise(LocalDateTime.now().minusHours(24))
                .tensionArterielle("115/70")
                .frequenceCardiaque(72)
                .temperature(36.6)
                .saturationOxygene(100)
                .poidsKg(62.0)
                .remarques("Constantes vitales normales")
                .build());

        // 9. Création des Admissions
        Admission admDupont = admissionRepository.save(Admission.builder()
                .patient(patientDupont)
                .departement(cardio)
                .medecinResponsable(medecinChefCardio)
                .dateEntree(LocalDateTime.now().minusDays(3))
                .numeroChambre("304")
                .numeroLit("Lit A")
                .statut(StatutAdmission.ADMIS)
                .motifAdmission("Bilan cardiologique complet sous surveillance")
                .build());

        admissionRepository.save(Admission.builder()
                .patient(patientDurand)
                .departement(cardio)
                .medecinResponsable(medecinCardio)
                .dateEntree(LocalDateTime.now().minusDays(4))
                .dateSortiePrevue(LocalDateTime.now().minusDays(3))
                .dateSortieReelle(LocalDateTime.now().minusDays(3))
                .numeroChambre("308")
                .numeroLit("Lit 1")
                .statut(StatutAdmission.SORTI)
                .motifAdmission("Hospitalisation de jour pour bilan")
                .build());

        // 10. Création des Rendez-Vous
        rendezVousRepository.save(RendezVous.builder()
                .patient(patientDupont)
                .medecin(medecinChefCardio)
                .departement(cardio)
                .dateHeure(LocalDateTime.now().plusDays(15).withHour(10).withMinute(0))
                .dureeMinutes(30)
                .statut(StatutRendezVous.CONFIRME)
                .motif("Consultation de contrôle post-bilan")
                .notes("Apporter les résultats du bilan biologique")
                .build());

        rendezVousRepository.save(RendezVous.builder()
                .patient(patientDurand)
                .medecin(medecinCardio)
                .departement(cardio)
                .dateHeure(LocalDateTime.now().plusDays(7).withHour(14).withMinute(30))
                .dureeMinutes(20)
                .statut(StatutRendezVous.PLANIFIE)
                .motif("Point sur les palpitations et résultats TSH")
                .build());

        // 11. Création de Factures & Paiements
        Facture factDupont = factureRepository.save(Facture.builder()
                .numeroFacture("FAC-2026-00100")
                .patient(patientDupont)
                .admission(admDupont)
                .montantTotal(new BigDecimal("1250.00"))
                .montantPaye(new BigDecimal("500.00"))
                .statut(StatutFacture.PARTIELLEMENT_PAYEE)
                .dateEmission(LocalDate.now().minusDays(2))
                .dateEcheance(LocalDate.now().plusDays(28))
                .build());

        paiementRepository.save(Paiement.builder()
                .facture(factDupont)
                .montant(new BigDecimal("500.00"))
                .modePaiement(ModePaiement.TIERS_PAYANT_SECURITE_SOCIALE)
                .datePaiement(LocalDateTime.now().minusDays(1))
                .referencePaiement("VIR-CPAM-998877")
                .validePar(comptable)
                .build());

        factureRepository.save(Facture.builder()
                .numeroFacture("FAC-2026-00101")
                .patient(patientDurand)
                .montantTotal(new BigDecimal("180.00"))
                .montantPaye(new BigDecimal("180.00"))
                .statut(StatutFacture.PAYEE)
                .dateEmission(LocalDate.now().minusDays(3))
                .dateEcheance(LocalDate.now().plusDays(27))
                .build());

        // 12. Création d'un Accès d'Urgence Brise-Glace (Break-Glass)
        // Le dr.bernard (médecin des urgences, non référent) demande un accès au dossier de Jean Dupont
        accesUrgenceRepository.save(AccesUrgence.builder()
                .medecin(medecinUrgences)
                .patient(patientDupont)
                .dateDebut(LocalDateTime.now().minusHours(2))
                .dateExpiration(LocalDateTime.now().plusHours(70))
                .motifUrgence("Patient admis aux urgences avec malaise vagal prolongé et antécédents cardiaques nécessitant accès immédiat au DME.")
                .actif(true)
                .justifie(true)
                .adresseIp("192.168.10.45")
                .build());

        log.info("=== Initialisation terminée : {} utilisateurs, {} patients, {} dossiers, {} consultations, {} factures ===",
                utilisateurRepository.count(),
                patientRepository.count(),
                dossierMedicalRepository.count(),
                consultationRepository.count(),
                factureRepository.count());
    }
}
