package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Admission;
import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.AdmissionRequest;
import com.paka.medicare.dto.response.AdmissionResponse;

import java.util.List;
import java.util.stream.Collectors;

public class AdmissionMapper {

    private AdmissionMapper() {}

    public static Admission toEntity(AdmissionRequest request, Patient patient, Departement departement, Utilisateur medecin) {
        if (request == null) return null;
        return Admission.builder()
                .patient(patient)
                .departement(departement)
                .medecinResponsable(medecin)
                .dateEntree(request.getDateEntree())
                .dateSortiePrevue(request.getDateSortiePrevue())
                .dateSortieReelle(request.getDateSortieReelle())
                .numeroChambre(request.getNumeroChambre())
                .numeroLit(request.getNumeroLit())
                .statut(request.getStatut())
                .motifAdmission(request.getMotifAdmission())
                .build();
    }

    public static void updateEntity(Admission entity, AdmissionRequest request, Patient patient, Departement departement, Utilisateur medecin) {
        if (entity == null || request == null) return;
        entity.setPatient(patient);
        entity.setDepartement(departement);
        entity.setMedecinResponsable(medecin);
        entity.setDateEntree(request.getDateEntree());
        entity.setDateSortiePrevue(request.getDateSortiePrevue());
        entity.setDateSortieReelle(request.getDateSortieReelle());
        entity.setNumeroChambre(request.getNumeroChambre());
        entity.setNumeroLit(request.getNumeroLit());
        entity.setStatut(request.getStatut());
        entity.setMotifAdmission(request.getMotifAdmission());
    }

    public static AdmissionResponse toResponse(Admission entity) {
        if (entity == null) return null;
        String medecinNom = entity.getMedecinResponsable() != null
                ? "Dr. " + entity.getMedecinResponsable().getPrenom() + " " + entity.getMedecinResponsable().getNom() : null;
        return AdmissionResponse.builder()
                .id(entity.getId())
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .patientNomComplet(entity.getPatient() != null ? entity.getPatient().getPrenom() + " " + entity.getPatient().getNom() : null)
                .departementId(entity.getDepartement() != null ? entity.getDepartement().getId() : null)
                .departementNom(entity.getDepartement() != null ? entity.getDepartement().getNom() : null)
                .medecinResponsableId(entity.getMedecinResponsable() != null ? entity.getMedecinResponsable().getId() : null)
                .medecinResponsableNomComplet(medecinNom)
                .dateEntree(entity.getDateEntree())
                .dateSortiePrevue(entity.getDateSortiePrevue())
                .dateSortieReelle(entity.getDateSortieReelle())
                .numeroChambre(entity.getNumeroChambre())
                .numeroLit(entity.getNumeroLit())
                .statut(entity.getStatut())
                .motifAdmission(entity.getMotifAdmission())
                .build();
    }

    public static List<AdmissionResponse> toResponseList(List<Admission> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(AdmissionMapper::toResponse).collect(Collectors.toList());
    }
}
