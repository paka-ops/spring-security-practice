package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.ExamenMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.ExamenMedicalRequest;
import com.paka.medicare.dto.response.ExamenMedicalResponse;

import java.util.List;
import java.util.stream.Collectors;

public class ExamenMedicalMapper {

    private ExamenMedicalMapper() {}

    public static ExamenMedical toEntity(ExamenMedicalRequest request, DossierMedical dossier, Utilisateur demandeur) {
        if (request == null) return null;
        return ExamenMedical.builder()
                .dossierMedical(dossier)
                .typeExamen(request.getTypeExamen())
                .nomExamen(request.getNomExamen())
                .medecinDemandeur(demandeur)
                .dateDemande(request.getDateDemande())
                .dateResultat(request.getDateResultat())
                .statut(request.getStatut())
                .resultat(request.getResultat())
                .commentaires(request.getCommentaires())
                .build();
    }

    public static void updateEntity(ExamenMedical entity, ExamenMedicalRequest request, DossierMedical dossier, Utilisateur demandeur) {
        if (entity == null || request == null) return;
        entity.setDossierMedical(dossier);
        entity.setTypeExamen(request.getTypeExamen());
        entity.setNomExamen(request.getNomExamen());
        entity.setMedecinDemandeur(demandeur);
        entity.setDateDemande(request.getDateDemande());
        entity.setDateResultat(request.getDateResultat());
        entity.setStatut(request.getStatut());
        entity.setResultat(request.getResultat());
        entity.setCommentaires(request.getCommentaires());
    }

    public static ExamenMedicalResponse toResponse(ExamenMedical entity) {
        if (entity == null) return null;
        String demandeurNom = entity.getMedecinDemandeur() != null
                ? "Dr. " + entity.getMedecinDemandeur().getPrenom() + " " + entity.getMedecinDemandeur().getNom() : null;
        return ExamenMedicalResponse.builder()
                .id(entity.getId())
                .dossierMedicalId(entity.getDossierMedical() != null ? entity.getDossierMedical().getId() : null)
                .typeExamen(entity.getTypeExamen())
                .nomExamen(entity.getNomExamen())
                .medecinDemandeurId(entity.getMedecinDemandeur() != null ? entity.getMedecinDemandeur().getId() : null)
                .medecinDemandeurNomComplet(demandeurNom)
                .dateDemande(entity.getDateDemande())
                .dateResultat(entity.getDateResultat())
                .statut(entity.getStatut())
                .resultat(entity.getResultat())
                .commentaires(entity.getCommentaires())
                .build();
    }

    public static List<ExamenMedicalResponse> toResponseList(List<ExamenMedical> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(ExamenMedicalMapper::toResponse).collect(Collectors.toList());
    }
}
