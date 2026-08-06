package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Consultation;
import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import com.paka.medicare.dto.request.ConsultationRequest;
import com.paka.medicare.dto.response.ConsultationResponse;
import com.paka.medicare.mapper.ConsultationMapper;
import com.paka.medicare.repository.ConsultationRepository;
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
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final UtilisateurRepository utilisateurRepository;

    public ConsultationResponse createConsultation(ConsultationRequest request) {
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable : " + request.getMedecinId()));
        Consultation consultation = ConsultationMapper.toEntity(request, dossier, medecin);
        Consultation saved = consultationRepository.save(consultation);
        return ConsultationMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ConsultationResponse> getAllConsultations() {
        return ConsultationMapper.toResponseList(consultationRepository.findAll());
    }

    @Transactional(readOnly = true)
    public ConsultationResponse getConsultationById(Long id) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consultation introuvable avec l'ID : " + id));
        return ConsultationMapper.toResponse(consultation);
    }

    @Transactional(readOnly = true)
    public List<ConsultationResponse> getConsultationsByDossierId(Long dossierId) {
        return ConsultationMapper.toResponseList(consultationRepository.findByDossierMedicalId(dossierId));
    }

    @Transactional(readOnly = true)
    public List<ConsultationResponse> getConsultationsByMedecinId(Long medecinId) {
        return ConsultationMapper.toResponseList(consultationRepository.findByMedecinId(medecinId));
    }

    @Transactional(readOnly = true)
    public List<ConsultationResponse> getConsultationsByDossierAndNiveau(Long dossierId, NiveauConfidentialite niveau) {
        return ConsultationMapper.toResponseList(consultationRepository.findByDossierMedicalIdAndNiveauConfidentialite(dossierId, niveau));
    }

    @Transactional(readOnly = true)
    public List<ConsultationResponse> getConsultationsByPatientId(Long patientId) {
        return ConsultationMapper.toResponseList(consultationRepository.findByDossierMedicalPatientId(patientId));
    }

    public ConsultationResponse updateConsultation(Long id, ConsultationRequest request) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Consultation introuvable avec l'ID : " + id));
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable : " + request.getMedecinId()));
        ConsultationMapper.updateEntity(consultation, request, dossier, medecin);
        Consultation saved = consultationRepository.save(consultation);
        return ConsultationMapper.toResponse(saved);
    }

    public void deleteConsultation(Long id) {
        if (!consultationRepository.existsById(id)) {
            throw new EntityNotFoundException("Consultation introuvable avec l'ID : " + id);
        }
        consultationRepository.deleteById(id);
    }
}
