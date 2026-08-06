package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.RendezVous;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.RendezVousRequest;
import com.paka.medicare.dto.response.RendezVousResponse;

import java.util.List;
import java.util.stream.Collectors;

public class RendezVousMapper {

    private RendezVousMapper() {}

    public static RendezVous toEntity(RendezVousRequest request, Patient patient, Utilisateur medecin, Departement departement) {
        if (request == null) return null;
        return RendezVous.builder()
                .patient(patient)
                .medecin(medecin)
                .departement(departement)
                .dateHeure(request.getDateHeure())
                .dureeMinutes(request.getDureeMinutes())
                .statut(request.getStatut())
                .motif(request.getMotif())
                .notes(request.getNotes())
                .build();
    }

    public static void updateEntity(RendezVous entity, RendezVousRequest request, Patient patient, Utilisateur medecin, Departement departement) {
        if (entity == null || request == null) return;
        entity.setPatient(patient);
        entity.setMedecin(medecin);
        entity.setDepartement(departement);
        entity.setDateHeure(request.getDateHeure());
        entity.setDureeMinutes(request.getDureeMinutes());
        entity.setStatut(request.getStatut());
        entity.setMotif(request.getMotif());
        entity.setNotes(request.getNotes());
    }

    public static RendezVousResponse toResponse(RendezVous entity) {
        if (entity == null) return null;
        String medecinNom = entity.getMedecin() != null
                ? "Dr. " + entity.getMedecin().getPrenom() + " " + entity.getMedecin().getNom() : null;
        return RendezVousResponse.builder()
                .id(entity.getId())
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .patientNomComplet(entity.getPatient() != null ? entity.getPatient().getPrenom() + " " + entity.getPatient().getNom() : null)
                .medecinId(entity.getMedecin() != null ? entity.getMedecin().getId() : null)
                .medecinNomComplet(medecinNom)
                .departementId(entity.getDepartement() != null ? entity.getDepartement().getId() : null)
                .departementNom(entity.getDepartement() != null ? entity.getDepartement().getNom() : null)
                .dateHeure(entity.getDateHeure())
                .dureeMinutes(entity.getDureeMinutes())
                .statut(entity.getStatut())
                .motif(entity.getMotif())
                .notes(entity.getNotes())
                .build();
    }

    public static List<RendezVousResponse> toResponseList(List<RendezVous> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(RendezVousMapper::toResponse).collect(Collectors.toList());
    }
}
