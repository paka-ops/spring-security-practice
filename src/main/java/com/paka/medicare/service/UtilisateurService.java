package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.Role;
import com.paka.medicare.dto.request.UtilisateurRequest;
import com.paka.medicare.dto.response.UtilisateurResponse;
import com.paka.medicare.mapper.UtilisateurMapper;
import com.paka.medicare.repository.DepartementRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final DepartementRepository departementRepository;

    public UtilisateurResponse createUtilisateur(UtilisateurRequest request) {
        Departement departement = null;
        if (request.getDepartementId() != null) {
            departement = departementRepository.findById(request.getDepartementId())
                    .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        }
        Utilisateur utilisateur = UtilisateurMapper.toEntity(request, departement);
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        return UtilisateurMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<UtilisateurResponse> getAllUtilisateurs() {
        return UtilisateurMapper.toResponseList(utilisateurRepository.findAll());
    }

    @Transactional(readOnly = true)
    public UtilisateurResponse getUtilisateurById(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable avec l'ID : " + id));
        return UtilisateurMapper.toResponse(utilisateur);
    }

    @Transactional(readOnly = true)
    public UtilisateurResponse getUtilisateurByEmail(String email) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable avec l'email : " + email));
        return UtilisateurMapper.toResponse(utilisateur);
    }

    @Transactional(readOnly = true)
    public List<UtilisateurResponse> getUtilisateursByRole(Role role) {
        return UtilisateurMapper.toResponseList(utilisateurRepository.findByRole(role));
    }

    @Transactional(readOnly = true)
    public List<UtilisateurResponse> getUtilisateursByDepartement(Long departementId) {
        return UtilisateurMapper.toResponseList(utilisateurRepository.findByDepartementId(departementId));
    }

    public UtilisateurResponse updateUtilisateur(Long id, UtilisateurRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable avec l'ID : " + id));
        Departement departement = null;
        if (request.getDepartementId() != null) {
            departement = departementRepository.findById(request.getDepartementId())
                    .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        }
        UtilisateurMapper.updateEntity(utilisateur, request, departement);
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        return UtilisateurMapper.toResponse(saved);
    }

    public void deleteUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new EntityNotFoundException("Utilisateur introuvable avec l'ID : " + id);
        }
        utilisateurRepository.deleteById(id);
    }
}
