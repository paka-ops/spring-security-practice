package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.dto.request.PatientRequest;
import com.paka.medicare.dto.response.PatientResponse;
import com.paka.medicare.mapper.PatientMapper;
import com.paka.medicare.repository.PatientRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;
    private final UtilisateurRepository utilisateurRepository;

    public PatientResponse createPatient(PatientRequest request) {
        Utilisateur medecin = null;
        if (request.getMedecinReferentId() != null) {
            medecin = utilisateurRepository.findById(request.getMedecinReferentId())
                    .orElseThrow(() -> new EntityNotFoundException("Médecin référent introuvable : " + request.getMedecinReferentId()));
        }
        Utilisateur compte = null;
        if (request.getCompteUtilisateurId() != null) {
            compte = utilisateurRepository.findById(request.getCompteUtilisateurId())
                    .orElseThrow(() -> new EntityNotFoundException("Compte utilisateur introuvable : " + request.getCompteUtilisateurId()));
        }
        Patient patient = PatientMapper.toEntity(request, medecin, compte);
        Patient saved = patientRepository.save(patient);
        return PatientMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getAllPatients() {
        return PatientMapper.toResponseList(patientRepository.findAll());
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable avec l'ID : " + id));
        return PatientMapper.toResponse(patient);
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientByNss(String nss) {
        Patient patient = patientRepository.findByNumeroSecuriteSociale(nss)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable avec le NSS : " + nss));
        return PatientMapper.toResponse(patient);
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getPatientsByMedecinReferent(Long medecinId) {
        return PatientMapper.toResponseList(patientRepository.findByMedecinReferentId(medecinId));
    }

    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable avec l'ID : " + id));
        Utilisateur medecin = null;
        if (request.getMedecinReferentId() != null) {
            medecin = utilisateurRepository.findById(request.getMedecinReferentId())
                    .orElseThrow(() -> new EntityNotFoundException("Médecin référent introuvable : " + request.getMedecinReferentId()));
        }
        Utilisateur compte = null;
        if (request.getCompteUtilisateurId() != null) {
            compte = utilisateurRepository.findById(request.getCompteUtilisateurId())
                    .orElseThrow(() -> new EntityNotFoundException("Compte utilisateur introuvable : " + request.getCompteUtilisateurId()));
        }
        PatientMapper.updateEntity(patient, request, medecin, compte);
        Patient saved = patientRepository.save(patient);
        return PatientMapper.toResponse(saved);
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new EntityNotFoundException("Patient introuvable avec l'ID : " + id);
        }
        patientRepository.deleteById(id);
    }
}
