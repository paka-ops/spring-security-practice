package com.paka.medicare.service;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.enumeration.StatutDossier;
import com.paka.medicare.dto.request.DossierMedicalRequest;
import com.paka.medicare.dto.response.DossierMedicalResponse;
import com.paka.medicare.mapper.DossierMedicalMapper;
import com.paka.medicare.repository.DossierMedicalRepository;
import com.paka.medicare.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DossierMedicalService {

    private final DossierMedicalRepository dossierMedicalRepository;
    private final PatientRepository patientRepository;

    public DossierMedicalResponse createDossier(DossierMedicalRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        DossierMedical dossier = DossierMedicalMapper.toEntity(request, patient);
        DossierMedical saved = dossierMedicalRepository.save(dossier);
        return DossierMedicalMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<DossierMedicalResponse> getAllDossiers() {
        return DossierMedicalMapper.toResponseList(dossierMedicalRepository.findAll());
    }

    @Transactional(readOnly = true)
    public DossierMedicalResponse getDossierById(Long id) {
        DossierMedical dossier = dossierMedicalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable avec l'ID : " + id));
        return DossierMedicalMapper.toResponse(dossier);
    }

    @Transactional(readOnly = true)
    public DossierMedicalResponse getDossierByNumero(String numeroDossier) {
        DossierMedical dossier = dossierMedicalRepository.findByNumeroDossier(numeroDossier)
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + numeroDossier));
        return DossierMedicalMapper.toResponse(dossier);
    }

    @Transactional(readOnly = true)
    public DossierMedicalResponse getDossierByPatientId(Long patientId) {
        DossierMedical dossier = dossierMedicalRepository.findByPatientId(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Dossier introuvable pour le patient : " + patientId));
        return DossierMedicalMapper.toResponse(dossier);
    }

    @Transactional(readOnly = true)
    public List<DossierMedicalResponse> getDossiersByStatut(StatutDossier statut) {
        return DossierMedicalMapper.toResponseList(dossierMedicalRepository.findByStatut(statut));
    }

    @Transactional(readOnly = true)
    public List<DossierMedicalResponse> getDossiersByMedecinReferent(Long medecinId) {
        return DossierMedicalMapper.toResponseList(dossierMedicalRepository.findByPatientMedecinReferentId(medecinId));
    }

    public DossierMedicalResponse updateDossier(Long id, DossierMedicalRequest request) {
        DossierMedical dossier = dossierMedicalRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable avec l'ID : " + id));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        DossierMedicalMapper.updateEntity(dossier, request, patient);
        DossierMedical saved = dossierMedicalRepository.save(dossier);
        return DossierMedicalMapper.toResponse(saved);
    }

    public void deleteDossier(Long id) {
        if (!dossierMedicalRepository.existsById(id)) {
            throw new EntityNotFoundException("Dossier médical introuvable avec l'ID : " + id);
        }
        dossierMedicalRepository.deleteById(id);
    }
}
