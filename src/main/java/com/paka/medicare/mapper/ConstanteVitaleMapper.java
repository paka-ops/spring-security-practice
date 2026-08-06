package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.ConstanteVitale;
import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.ConstanteVitaleRequest;
import com.paka.medicare.dto.response.ConstanteVitaleResponse;

import java.util.List;
import java.util.stream.Collectors;

public class ConstanteVitaleMapper {

    private ConstanteVitaleMapper() {}

    public static ConstanteVitale toEntity(ConstanteVitaleRequest request, DossierMedical dossier, Utilisateur infirmier) {
        if (request == null) return null;
        return ConstanteVitale.builder()
                .dossierMedical(dossier)
                .infirmier(infirmier)
                .datePrise(request.getDatePrise())
                .tensionArterielle(request.getTensionArterielle())
                .frequenceCardiaque(request.getFrequenceCardiaque())
                .temperature(request.getTemperature())
                .saturationOxygene(request.getSaturationOxygene())
                .poidsKg(request.getPoidsKg())
                .remarques(request.getRemarques())
                .build();
    }

    public static void updateEntity(ConstanteVitale entity, ConstanteVitaleRequest request, DossierMedical dossier, Utilisateur infirmier) {
        if (entity == null || request == null) return;
        entity.setDossierMedical(dossier);
        entity.setInfirmier(infirmier);
        entity.setDatePrise(request.getDatePrise());
        entity.setTensionArterielle(request.getTensionArterielle());
        entity.setFrequenceCardiaque(request.getFrequenceCardiaque());
        entity.setTemperature(request.getTemperature());
        entity.setSaturationOxygene(request.getSaturationOxygene());
        entity.setPoidsKg(request.getPoidsKg());
        entity.setRemarques(request.getRemarques());
    }

    public static ConstanteVitaleResponse toResponse(ConstanteVitale entity) {
        if (entity == null) return null;
        String infirmierNom = entity.getInfirmier() != null
                ? entity.getInfirmier().getPrenom() + " " + entity.getInfirmier().getNom() : null;
        return ConstanteVitaleResponse.builder()
                .id(entity.getId())
                .dossierMedicalId(entity.getDossierMedical() != null ? entity.getDossierMedical().getId() : null)
                .infirmierId(entity.getInfirmier() != null ? entity.getInfirmier().getId() : null)
                .infirmierNomComplet(infirmierNom)
                .datePrise(entity.getDatePrise())
                .tensionArterielle(entity.getTensionArterielle())
                .frequenceCardiaque(entity.getFrequenceCardiaque())
                .temperature(entity.getTemperature())
                .saturationOxygene(entity.getSaturationOxygene())
                .poidsKg(entity.getPoidsKg())
                .remarques(entity.getRemarques())
                .build();
    }

    public static List<ConstanteVitaleResponse> toResponseList(List<ConstanteVitale> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(ConstanteVitaleMapper::toResponse).collect(Collectors.toList());
    }
}
