package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.dto.request.DepartementRequest;
import com.paka.medicare.dto.response.DepartementResponse;

import java.util.List;
import java.util.stream.Collectors;

public class DepartementMapper {

    private DepartementMapper() {}

    public static Departement toEntity(DepartementRequest request) {
        if (request == null) return null;
        return Departement.builder()
                .nom(request.getNom())
                .specialite(request.getSpecialite())
                .batiment(request.getBatiment())
                .description(request.getDescription())
                .capaciteLits(request.getCapaciteLits())
                .build();
    }

    public static void updateEntity(Departement entity, DepartementRequest request) {
        if (entity == null || request == null) return;
        entity.setNom(request.getNom());
        entity.setSpecialite(request.getSpecialite());
        entity.setBatiment(request.getBatiment());
        entity.setDescription(request.getDescription());
        entity.setCapaciteLits(request.getCapaciteLits());
    }

    public static DepartementResponse toResponse(Departement entity) {
        if (entity == null) return null;
        return DepartementResponse.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .specialite(entity.getSpecialite())
                .batiment(entity.getBatiment())
                .description(entity.getDescription())
                .capaciteLits(entity.getCapaciteLits())
                .build();
    }

    public static List<DepartementResponse> toResponseList(List<Departement> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(DepartementMapper::toResponse).collect(Collectors.toList());
    }
}
