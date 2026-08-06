package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.dto.request.DossierMedicalRequest;
import com.paka.medicare.dto.response.DossierMedicalResponse;

import java.util.List;
import java.util.stream.Collectors;

public class DossierMedicalMapper {

    private DossierMedicalMapper() {}

    public static DossierMedical toEntity(DossierMedicalRequest request, Patient patient) {
        if (request == null) return null;
        return DossierMedical.builder()
                .numeroDossier(request.getNumeroDossier())
                .patient(patient)
                .statut(request.getStatut())
                .dateCreation(request.getDateCreation())
                .antecedents(request.getAntecedents())
                .allergies(request.getAllergies())
                .groupeSanguin(request.getGroupeSanguin())
                .build();
    }

    public static void updateEntity(DossierMedical entity, DossierMedicalRequest request, Patient patient) {
        if (entity == null || request == null) return;
        entity.setNumeroDossier(request.getNumeroDossier());
        entity.setPatient(patient);
        entity.setStatut(request.getStatut());
        entity.setDateCreation(request.getDateCreation());
        entity.setAntecedents(request.getAntecedents());
        entity.setAllergies(request.getAllergies());
        entity.setGroupeSanguin(request.getGroupeSanguin());
    }

    public static DossierMedicalResponse toResponse(DossierMedical entity) {
        if (entity == null) return null;
        return DossierMedicalResponse.builder()
                .id(entity.getId())
                .numeroDossier(entity.getNumeroDossier())
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .patientNomComplet(entity.getPatient() != null ? entity.getPatient().getPrenom() + " " + entity.getPatient().getNom() : null)
                .patientNumeroSecuriteSociale(entity.getPatient() != null ? entity.getPatient().getNumeroSecuriteSociale() : null)
                .statut(entity.getStatut())
                .dateCreation(entity.getDateCreation())
                .antecedents(entity.getAntecedents())
                .allergies(entity.getAllergies())
                .groupeSanguin(entity.getGroupeSanguin())
                .build();
    }

    public static List<DossierMedicalResponse> toResponseList(List<DossierMedical> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(DossierMedicalMapper::toResponse).collect(Collectors.toList());
    }
}
