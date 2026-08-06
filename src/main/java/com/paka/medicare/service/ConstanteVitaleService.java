package com.paka.medicare.service;

import com.paka.medicare.domain.entity.ConstanteVitale;
import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.ConstanteVitaleRequest;
import com.paka.medicare.dto.response.ConstanteVitaleResponse;
import com.paka.medicare.mapper.ConstanteVitaleMapper;
import com.paka.medicare.repository.ConstanteVitaleRepository;
import com.paka.medicare.repository.DossierMedicalRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ConstanteVitaleService {

    private final ConstanteVitaleRepository constanteVitaleRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final UtilisateurRepository utilisateurRepository;

    public ConstanteVitaleResponse createConstante(ConstanteVitaleRequest request) {
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur infirmier = utilisateurRepository.findById(request.getInfirmierId())
                .orElseThrow(() -> new EntityNotFoundException("Infirmier introuvable : " + request.getInfirmierId()));
        ConstanteVitale constante = ConstanteVitaleMapper.toEntity(request, dossier, infirmier);
        ConstanteVitale saved = constanteVitaleRepository.save(constante);
        return ConstanteVitaleMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ConstanteVitaleResponse> getAllConstantes() {
        return ConstanteVitaleMapper.toResponseList(constanteVitaleRepository.findAll());
    }

    @Transactional(readOnly = true)
    public ConstanteVitaleResponse getConstanteById(Long id) {
        ConstanteVitale constante = constanteVitaleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Constante vitale introuvable avec l'ID : " + id));
        return ConstanteVitaleMapper.toResponse(constante);
    }

    @Transactional(readOnly = true)
    public List<ConstanteVitaleResponse> getConstantesByDossierId(Long dossierId) {
        return ConstanteVitaleMapper.toResponseList(constanteVitaleRepository.findByDossierMedicalIdOrderByDatePriseDesc(dossierId));
    }

    public ConstanteVitaleResponse updateConstante(Long id, ConstanteVitaleRequest request) {
        ConstanteVitale constante = constanteVitaleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Constante vitale introuvable avec l'ID : " + id));
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur infirmier = utilisateurRepository.findById(request.getInfirmierId())
                .orElseThrow(() -> new EntityNotFoundException("Infirmier introuvable : " + request.getInfirmierId()));
        ConstanteVitaleMapper.updateEntity(constante, request, dossier, infirmier);
        ConstanteVitale saved = constanteVitaleRepository.save(constante);
        return ConstanteVitaleMapper.toResponse(saved);
    }

    public void deleteConstante(Long id) {
        if (!constanteVitaleRepository.existsById(id)) {
            throw new EntityNotFoundException("Constante vitale introuvable avec l'ID : " + id);
        }
        constanteVitaleRepository.deleteById(id);
    }
}
