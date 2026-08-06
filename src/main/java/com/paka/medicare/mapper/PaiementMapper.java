package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Facture;
import com.paka.medicare.domain.entity.Paiement;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.PaiementRequest;
import com.paka.medicare.dto.response.PaiementResponse;

import java.util.List;
import java.util.stream.Collectors;

public class PaiementMapper {

    private PaiementMapper() {}

    public static Paiement toEntity(PaiementRequest request, Facture facture, Utilisateur comptable) {
        if (request == null) return null;
        return Paiement.builder()
                .facture(facture)
                .montant(request.getMontant())
                .modePaiement(request.getModePaiement())
                .datePaiement(request.getDatePaiement())
                .referencePaiement(request.getReferencePaiement())
                .validePar(comptable)
                .build();
    }

    public static PaiementResponse toResponse(Paiement entity) {
        if (entity == null) return null;
        String comptableNom = entity.getValidePar() != null
                ? entity.getValidePar().getPrenom() + " " + entity.getValidePar().getNom() : null;
        return PaiementResponse.builder()
                .id(entity.getId())
                .factureId(entity.getFacture() != null ? entity.getFacture().getId() : null)
                .numeroFacture(entity.getFacture() != null ? entity.getFacture().getNumeroFacture() : null)
                .montant(entity.getMontant())
                .modePaiement(entity.getModePaiement())
                .datePaiement(entity.getDatePaiement())
                .referencePaiement(entity.getReferencePaiement())
                .valideParId(entity.getValidePar() != null ? entity.getValidePar().getId() : null)
                .valideParNomComplet(comptableNom)
                .build();
    }

    public static List<PaiementResponse> toResponseList(List<Paiement> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(PaiementMapper::toResponse).collect(Collectors.toList());
    }
}
