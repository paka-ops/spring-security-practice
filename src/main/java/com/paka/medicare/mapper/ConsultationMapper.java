package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Consultation;
import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.ConsultationRequest;
import com.paka.medicare.dto.response.ConsultationResponse;

import java.util.List;
import java.util.stream.Collectors;

public class ConsultationMapper {

    private ConsultationMapper() {}

    public static Consultation toEntity(ConsultationRequest request, DossierMedical dossier, Utilisateur medecin) {
        if (request == null) return null;
        return Consultation.builder()
                .dossierMedical(dossier)
                .medecin(medecin)
                .dateConsultation(request.getDateConsultation())
                .motif(request.getMotif())
                .diagnostic(request.getDiagnostic())
                .observations(request.getObservations())
                .niveauConfidentialite(request.getNiveauConfidentialite())
                .cloturee(request.getCloturee())
                .build();
    }

    public static void updateEntity(Consultation entity, ConsultationRequest request, DossierMedical dossier, Utilisateur medecin) {
        if (entity == null || request == null) return;
        entity.setDossierMedical(dossier);
        entity.setMedecin(medecin);
        entity.setDateConsultation(request.getDateConsultation());
        entity.setMotif(request.getMotif());
        entity.setDiagnostic(request.getDiagnostic());
        entity.setObservations(request.getObservations());
        entity.setNiveauConfidentialite(request.getNiveauConfidentialite());
        entity.setCloturee(request.getCloturee());
    }

    public static ConsultationResponse toResponse(Consultation entity) {
        if (entity == null) return null;
        String medecinNom = entity.getMedecin() != null ? "Dr. " + entity.getMedecin().getPrenom() + " " + entity.getMedecin().getNom() : null;
        return ConsultationResponse.builder()
                .id(entity.getId())
                .dossierMedicalId(entity.getDossierMedical() != null ? entity.getDossierMedical().getId() : null)
                .medecinId(entity.getMedecin() != null ? entity.getMedecin().getId() : null)
                .medecinNomComplet(medecinNom)
                .dateConsultation(entity.getDateConsultation())
                .motif(entity.getMotif())
                .diagnostic(entity.getDiagnostic())
                .observations(entity.getObservations())
                .niveauConfidentialite(entity.getNiveauConfidentialite())
                .cloturee(entity.getCloturee())
                .build();
    }

    public static List<ConsultationResponse> toResponseList(List<Consultation> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(ConsultationMapper::toResponse).collect(Collectors.toList());
    }
}
