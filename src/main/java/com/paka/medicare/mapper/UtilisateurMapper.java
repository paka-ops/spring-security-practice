package com.paka.medicare.mapper;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.UtilisateurRequest;
import com.paka.medicare.dto.response.UtilisateurResponse;

import java.util.List;
import java.util.stream.Collectors;

public class UtilisateurMapper {

    private UtilisateurMapper() {}

    public static Utilisateur toEntity(UtilisateurRequest request, Departement departement) {
        if (request == null) return null;
        return Utilisateur.builder()
                .email(request.getEmail())
                .motDePasse(request.getMotDePasse())
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .role(request.getRole())
                .actif(request.getActif())
                .departement(departement)
                .telephone(request.getTelephone())
                .matricule(request.getMatricule())
                .build();
    }

    public static void updateEntity(Utilisateur entity, UtilisateurRequest request, Departement departement) {
        if (entity == null || request == null) return;
        entity.setEmail(request.getEmail());
        if (request.getMotDePasse() != null && !request.getMotDePasse().isBlank()) {
            entity.setMotDePasse(request.getMotDePasse());
        }
        entity.setNom(request.getNom());
        entity.setPrenom(request.getPrenom());
        entity.setRole(request.getRole());
        entity.setActif(request.getActif());
        entity.setDepartement(departement);
        entity.setTelephone(request.getTelephone());
        entity.setMatricule(request.getMatricule());
    }

    public static UtilisateurResponse toResponse(Utilisateur entity) {
        if (entity == null) return null;
        return UtilisateurResponse.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .role(entity.getRole())
                .actif(entity.getActif())
                .departementId(entity.getDepartement() != null ? entity.getDepartement().getId() : null)
                .departementNom(entity.getDepartement() != null ? entity.getDepartement().getNom() : null)
                .telephone(entity.getTelephone())
                .matricule(entity.getMatricule())
                .build();
    }

    public static List<UtilisateurResponse> toResponseList(List<Utilisateur> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(UtilisateurMapper::toResponse).collect(Collectors.toList());
    }
}
