package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.LignePrescription;
import com.paka.medicare.domain.entity.Prescription;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.LignePrescriptionRequest;
import com.paka.medicare.dto.request.PrescriptionRequest;
import com.paka.medicare.dto.response.LignePrescriptionResponse;
import com.paka.medicare.dto.response.PrescriptionResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionMapper {

    private PrescriptionMapper() {}

    public static Prescription toEntity(PrescriptionRequest request, DossierMedical dossier, Utilisateur prescripteur, Utilisateur pharmacien) {
        if (request == null) return null;
        Prescription prescription = Prescription.builder()
                .dossierMedical(dossier)
                .medecinPrescripteur(prescripteur)
                .datePrescription(request.getDatePrescription())
                .statut(request.getStatut())
                .observations(request.getObservations())
                .pharmacienValidateur(pharmacien)
                .lignes(new ArrayList<>())
                .build();

        if (request.getLignes() != null) {
            for (LignePrescriptionRequest ligneReq : request.getLignes()) {
                LignePrescription ligne = toLigneEntity(ligneReq, prescription);
                prescription.getLignes().add(ligne);
            }
        }
        return prescription;
    }

    public static void updateEntity(Prescription entity, PrescriptionRequest request, DossierMedical dossier, Utilisateur prescripteur, Utilisateur pharmacien) {
        if (entity == null || request == null) return;
        entity.setDossierMedical(dossier);
        entity.setMedecinPrescripteur(prescripteur);
        entity.setDatePrescription(request.getDatePrescription());
        entity.setStatut(request.getStatut());
        entity.setObservations(request.getObservations());
        entity.setPharmacienValidateur(pharmacien);

        entity.getLignes().clear();
        if (request.getLignes() != null) {
            for (LignePrescriptionRequest ligneReq : request.getLignes()) {
                LignePrescription ligne = toLigneEntity(ligneReq, entity);
                entity.getLignes().add(ligne);
            }
        }
    }

    public static LignePrescription toLigneEntity(LignePrescriptionRequest req, Prescription prescription) {
        if (req == null) return null;
        return LignePrescription.builder()
                .prescription(prescription)
                .nomMedicament(req.getNomMedicament())
                .dosage(req.getDosage())
                .frequence(req.getFrequence())
                .dureeJours(req.getDureeJours())
                .delivree(req.getDelivree() != null ? req.getDelivree() : false)
                .build();
    }

    public static LignePrescriptionResponse toLigneResponse(LignePrescription entity) {
        if (entity == null) return null;
        return LignePrescriptionResponse.builder()
                .id(entity.getId())
                .nomMedicament(entity.getNomMedicament())
                .dosage(entity.getDosage())
                .frequence(entity.getFrequence())
                .dureeJours(entity.getDureeJours())
                .delivree(entity.getDelivree())
                .build();
    }

    public static PrescriptionResponse toResponse(Prescription entity) {
        if (entity == null) return null;
        String prescripteurNom = entity.getMedecinPrescripteur() != null
                ? "Dr. " + entity.getMedecinPrescripteur().getPrenom() + " " + entity.getMedecinPrescripteur().getNom() : null;
        String pharmacienNom = entity.getPharmacienValidateur() != null
                ? entity.getPharmacienValidateur().getPrenom() + " " + entity.getPharmacienValidateur().getNom() : null;

        List<LignePrescriptionResponse> lignesResp = entity.getLignes() != null
                ? entity.getLignes().stream().map(PrescriptionMapper::toLigneResponse).collect(Collectors.toList())
                : List.of();

        return PrescriptionResponse.builder()
                .id(entity.getId())
                .dossierMedicalId(entity.getDossierMedical() != null ? entity.getDossierMedical().getId() : null)
                .medecinPrescripteurId(entity.getMedecinPrescripteur() != null ? entity.getMedecinPrescripteur().getId() : null)
                .medecinPrescripteurNomComplet(prescripteurNom)
                .datePrescription(entity.getDatePrescription())
                .statut(entity.getStatut())
                .observations(entity.getObservations())
                .pharmacienValidateurId(entity.getPharmacienValidateur() != null ? entity.getPharmacienValidateur().getId() : null)
                .pharmacienValidateurNomComplet(pharmacienNom)
                .lignes(lignesResp)
                .build();
    }

    public static List<PrescriptionResponse> toResponseList(List<Prescription> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(PrescriptionMapper::toResponse).collect(Collectors.toList());
    }
}
