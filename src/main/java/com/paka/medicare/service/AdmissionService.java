package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Admission;
import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.StatutAdmission;
import com.paka.medicare.dto.request.AdmissionRequest;
import com.paka.medicare.dto.response.AdmissionResponse;
import com.paka.medicare.mapper.AdmissionMapper;
import com.paka.medicare.repository.AdmissionRepository;
import com.paka.medicare.repository.DepartementRepository;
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
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final PatientRepository patientRepository;
    private final DepartementRepository departementRepository;
    private final UtilisateurRepository utilisateurRepository;

    public AdmissionResponse createAdmission(AdmissionRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Departement departement = departementRepository.findById(request.getDepartementId())
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinResponsableId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin responsable introuvable : " + request.getMedecinResponsableId()));
        Admission admission = AdmissionMapper.toEntity(request, patient, departement, medecin);
        Admission saved = admissionRepository.save(admission);
        return AdmissionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<AdmissionResponse> getAllAdmissions() {
        return AdmissionMapper.toResponseList(admissionRepository.findAll());
    }

    @Transactional(readOnly = true)
    public AdmissionResponse getAdmissionById(Long id) {
        Admission admission = admissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Admission introuvable avec l'ID : " + id));
        return AdmissionMapper.toResponse(admission);
    }

    @Transactional(readOnly = true)
    public List<AdmissionResponse> getAdmissionsByPatientId(Long patientId) {
        return AdmissionMapper.toResponseList(admissionRepository.findByPatientId(patientId));
    }

    @Transactional(readOnly = true)
    public List<AdmissionResponse> getAdmissionsByDepartementId(Long departementId) {
        return AdmissionMapper.toResponseList(admissionRepository.findByDepartementId(departementId));
    }

    @Transactional(readOnly = true)
    public List<AdmissionResponse> getAdmissionsByStatut(StatutAdmission statut) {
        return AdmissionMapper.toResponseList(admissionRepository.findByStatut(statut));
    }

    public AdmissionResponse updateAdmission(Long id, AdmissionRequest request) {
        Admission admission = admissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Admission introuvable avec l'ID : " + id));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Departement departement = departementRepository.findById(request.getDepartementId())
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinResponsableId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin responsable introuvable : " + request.getMedecinResponsableId()));
        AdmissionMapper.updateEntity(admission, request, patient, departement, medecin);
        Admission saved = admissionRepository.save(admission);
        return AdmissionMapper.toResponse(saved);
    }

    public void deleteAdmission(Long id) {
        if (!admissionRepository.existsById(id)) {
            throw new EntityNotFoundException("Admission introuvable avec l'ID : " + id);
        }
        admissionRepository.deleteById(id);
    }
}
