package com.paka.medicare.service;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.ExamenMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.dto.request.ExamenMedicalRequest;
import com.paka.medicare.dto.response.ExamenMedicalResponse;
import com.paka.medicare.mapper.ExamenMedicalMapper;
import com.paka.medicare.repository.DossierMedicalRepository;
import com.paka.medicare.repository.ExamenMedicalRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ExamenMedicalService {

    private final ExamenMedicalRepository examenMedicalRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final UtilisateurRepository utilisateurRepository;

    public ExamenMedicalResponse createExamen(ExamenMedicalRequest request) {
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur demandeur = utilisateurRepository.findById(request.getMedecinDemandeurId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin demandeur introuvable : " + request.getMedecinDemandeurId()));
        ExamenMedical examen = ExamenMedicalMapper.toEntity(request, dossier, demandeur);
        ExamenMedical saved = examenMedicalRepository.save(examen);
        return ExamenMedicalMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ExamenMedicalResponse> getAllExamens() {
        return ExamenMedicalMapper.toResponseList(examenMedicalRepository.findAll());
    }

    @Transactional(readOnly = true)
    public ExamenMedicalResponse getExamenById(Long id) {
        ExamenMedical examen = examenMedicalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Examen introuvable avec l'ID : " + id));
        return ExamenMedicalMapper.toResponse(examen);
    }

    @Transactional(readOnly = true)
    public List<ExamenMedicalResponse> getExamensByDossierId(Long dossierId) {
        return ExamenMedicalMapper.toResponseList(examenMedicalRepository.findByDossierMedicalId(dossierId));
    }

    @Transactional(readOnly = true)
    public List<ExamenMedicalResponse> getExamensByStatut(StatutExamen statut) {
        return ExamenMedicalMapper.toResponseList(examenMedicalRepository.findByStatut(statut));
    }

    public ExamenMedicalResponse updateExamen(Long id, ExamenMedicalRequest request) {
        ExamenMedical examen = examenMedicalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Examen introuvable avec l'ID : " + id));
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur demandeur = utilisateurRepository.findById(request.getMedecinDemandeurId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin demandeur introuvable : " + request.getMedecinDemandeurId()));
        ExamenMedicalMapper.updateEntity(examen, request, dossier, demandeur);
        ExamenMedical saved = examenMedicalRepository.save(examen);
        return ExamenMedicalMapper.toResponse(saved);
    }

    public void deleteExamen(Long id) {
        if (!examenMedicalRepository.existsById(id)) {
            throw new EntityNotFoundException("Examen introuvable avec l'ID : " + id);
        }
        examenMedicalRepository.deleteById(id);
    }
}
