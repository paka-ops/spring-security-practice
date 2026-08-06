package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.AccesUrgence;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.AccesUrgenceRequest;
import com.paka.medicare.dto.response.AccesUrgenceResponse;

import java.util.List;
import java.util.stream.Collectors;

public class AccesUrgenceMapper {

    private AccesUrgenceMapper() {}

    public static AccesUrgence toEntity(AccesUrgenceRequest request, Utilisateur medecin, Patient patient) {
        if (request == null) return null;
        return AccesUrgence.builder()
                .medecin(medecin)
                .patient(patient)
                .dateDebut(request.getDateDebut())
                .dateExpiration(request.getDateExpiration())
                .motifUrgence(request.getMotifUrgence())
                .actif(request.getActif())
                .justifie(request.getJustifie())
                .adresseIp(request.getAdresseIp())
                .build();
    }

    public static void updateEntity(AccesUrgence entity, AccesUrgenceRequest request, Utilisateur medecin, Patient patient) {
        if (entity == null || request == null) return;
        entity.setMedecin(medecin);
        entity.setPatient(patient);
        entity.setDateDebut(request.getDateDebut());
        entity.setDateExpiration(request.getDateExpiration());
        entity.setMotifUrgence(request.getMotifUrgence());
        entity.setActif(request.getActif());
        entity.setJustifie(request.getJustifie());
        entity.setAdresseIp(request.getAdresseIp());
    }

    public static AccesUrgenceResponse toResponse(AccesUrgence entity) {
        if (entity == null) return null;
        String medecinNom = entity.getMedecin() != null
                ? "Dr. " + entity.getMedecin().getPrenom() + " " + entity.getMedecin().getNom() : null;
        String patientNom = entity.getPatient() != null
                ? entity.getPatient().getPrenom() + " " + entity.getPatient().getNom() : null;
        return AccesUrgenceResponse.builder()
                .id(entity.getId())
                .medecinId(entity.getMedecin() != null ? entity.getMedecin().getId() : null)
                .medecinNomComplet(medecinNom)
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .patientNomComplet(patientNom)
                .dateDebut(entity.getDateDebut())
                .dateExpiration(entity.getDateExpiration())
                .motifUrgence(entity.getMotifUrgence())
                .actif(entity.getActif())
                .justifie(entity.getJustifie())
                .adresseIp(entity.getAdresseIp())
                .build();
    }

    public static List<AccesUrgenceResponse> toResponseList(List<AccesUrgence> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(AccesUrgenceMapper::toResponse).collect(Collectors.toList());
    }
}
