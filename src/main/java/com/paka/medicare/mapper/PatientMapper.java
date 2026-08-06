package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.PatientRequest;
import com.paka.medicare.dto.response.PatientResponse;

import java.util.List;
import java.util.stream.Collectors;

public class PatientMapper {

    private PatientMapper() {}

    public static Patient toEntity(PatientRequest request, Utilisateur medecinReferent, Utilisateur compteUtilisateur) {
        if (request == null) return null;
        return Patient.builder()
                .numeroSecuriteSociale(request.getNumeroSecuriteSociale())
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .dateNaissance(request.getDateNaissance())
                .adresse(request.getAdresse())
                .telephone(request.getTelephone())
                .email(request.getEmail())
                .medecinReferent(medecinReferent)
                .compteUtilisateur(compteUtilisateur)
                .build();
    }

    public static void updateEntity(Patient entity, PatientRequest request, Utilisateur medecinReferent, Utilisateur compteUtilisateur) {
        if (entity == null || request == null) return;
        entity.setNumeroSecuriteSociale(request.getNumeroSecuriteSociale());
        entity.setNom(request.getNom());
        entity.setPrenom(request.getPrenom());
        entity.setDateNaissance(request.getDateNaissance());
        entity.setAdresse(request.getAdresse());
        entity.setTelephone(request.getTelephone());
        entity.setEmail(request.getEmail());
        entity.setMedecinReferent(medecinReferent);
        entity.setCompteUtilisateur(compteUtilisateur);
    }

    public static PatientResponse toResponse(Patient entity) {
        if (entity == null) return null;
        String nomCompletMedecin = null;
        if (entity.getMedecinReferent() != null) {
            nomCompletMedecin = "Dr. " + entity.getMedecinReferent().getPrenom() + " " + entity.getMedecinReferent().getNom();
        }
        return PatientResponse.builder()
                .id(entity.getId())
                .numeroSecuriteSociale(entity.getNumeroSecuriteSociale())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .dateNaissance(entity.getDateNaissance())
                .adresse(entity.getAdresse())
                .telephone(entity.getTelephone())
                .email(entity.getEmail())
                .medecinReferentId(entity.getMedecinReferent() != null ? entity.getMedecinReferent().getId() : null)
                .medecinReferentNomComplet(nomCompletMedecin)
                .compteUtilisateurId(entity.getCompteUtilisateur() != null ? entity.getCompteUtilisateur().getId() : null)
                .build();
    }

    public static List<PatientResponse> toResponseList(List<Patient> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(PatientMapper::toResponse).collect(Collectors.toList());
    }
}
