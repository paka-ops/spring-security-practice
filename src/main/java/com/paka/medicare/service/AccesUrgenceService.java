package com.paka.medicare.service;

import com.paka.medicare.domain.entity.AccesUrgence;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.AccesUrgenceRequest;
import com.paka.medicare.dto.response.AccesUrgenceResponse;
import com.paka.medicare.mapper.AccesUrgenceMapper;
import com.paka.medicare.repository.AccesUrgenceRepository;
import com.paka.medicare.repository.PatientRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AccesUrgenceService {

    private final AccesUrgenceRepository accesUrgenceRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PatientRepository patientRepository;

    public AccesUrgenceResponse declarerAccesUrgence(AccesUrgenceRequest request) {
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable : " + request.getMedecinId()));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));

        AccesUrgence acces = AccesUrgenceMapper.toEntity(request, medecin, patient);
        AccesUrgence saved = accesUrgenceRepository.save(acces);
        return AccesUrgenceMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<AccesUrgenceResponse> getAllAccesUrgence() {
        return AccesUrgenceMapper.toResponseList(accesUrgenceRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<AccesUrgenceResponse> getAccesActifs() {
        return AccesUrgenceMapper.toResponseList(accesUrgenceRepository.findByActifTrue());
    }

    @Transactional(readOnly = true)
    public List<AccesUrgenceResponse> getAccesByMedecin(Long medecinId) {
        return AccesUrgenceMapper.toResponseList(accesUrgenceRepository.findByMedecinId(medecinId));
    }

    @Transactional(readOnly = true)
    public List<AccesUrgenceResponse> getAccesByPatient(Long patientId) {
        return AccesUrgenceMapper.toResponseList(accesUrgenceRepository.findByPatientId(patientId));
    }

    /**
     * Vérifie si un médecin dispose d'un droit d'accès d'urgence actif et non expiré
     * pour le patient spécifié.
     *
     * <p>Méthode pivot conçue pour simplifier la mise en œuvre de votre politique ABAC /
     * Custom Permission Evaluator lors de la sécurisation du projet.
     */
    @Transactional(readOnly = true)
    public boolean isEmergencyAccessActive(Long medecinId, Long patientId) {
        return accesUrgenceRepository
                .findFirstByMedecinIdAndPatientIdAndActifTrueAndDateExpirationAfter(medecinId, patientId, LocalDateTime.now())
                .isPresent();
    }

    public void revoquerAccesUrgence(Long id) {
        AccesUrgence acces = accesUrgenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Accès d'urgence introuvable : " + id));
        acces.setActif(false);
        accesUrgenceRepository.save(acces);
    }
}
