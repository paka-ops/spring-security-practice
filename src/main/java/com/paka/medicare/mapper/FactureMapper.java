package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Admission;
import com.paka.medicare.domain.entity.Facture;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.dto.request.FactureRequest;
import com.paka.medicare.dto.response.FactureResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class FactureMapper {

    private FactureMapper() {}

    public static Facture toEntity(FactureRequest request, Patient patient, Admission admission) {
        if (request == null) return null;
        return Facture.builder()
                .numeroFacture(request.getNumeroFacture())
                .patient(patient)
                .admission(admission)
                .montantTotal(request.getMontantTotal())
                .montantPaye(request.getMontantPaye())
                .statut(request.getStatut())
                .dateEmission(request.getDateEmission())
                .dateEcheance(request.getDateEcheance())
                .build();
    }

    public static void updateEntity(Facture entity, FactureRequest request, Patient patient, Admission admission) {
        if (entity == null || request == null) return;
        entity.setNumeroFacture(request.getNumeroFacture());
        entity.setPatient(patient);
        entity.setAdmission(admission);
        entity.setMontantTotal(request.getMontantTotal());
        entity.setMontantPaye(request.getMontantPaye());
        entity.setStatut(request.getStatut());
        entity.setDateEmission(request.getDateEmission());
        entity.setDateEcheance(request.getDateEcheance());
    }

    public static FactureResponse toResponse(Facture entity) {
        if (entity == null) return null;
        BigDecimal solde = (entity.getMontantTotal() != null && entity.getMontantPaye() != null)
                ? entity.getMontantTotal().subtract(entity.getMontantPaye())
                : BigDecimal.ZERO;

        return FactureResponse.builder()
                .id(entity.getId())
                .numeroFacture(entity.getNumeroFacture())
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .patientNomComplet(entity.getPatient() != null ? entity.getPatient().getPrenom() + " " + entity.getPatient().getNom() : null)
                .admissionId(entity.getAdmission() != null ? entity.getAdmission().getId() : null)
                .montantTotal(entity.getMontantTotal())
                .montantPaye(entity.getMontantPaye())
                .soldeRestant(solde)
                .statut(entity.getStatut())
                .dateEmission(entity.getDateEmission())
                .dateEcheance(entity.getDateEcheance())
                .build();
    }

    public static List<FactureResponse> toResponseList(List<Facture> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(FactureMapper::toResponse).collect(Collectors.toList());
    }
}
