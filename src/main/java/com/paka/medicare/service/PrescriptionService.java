package com.paka.medicare.service;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.entity.LignePrescription;
import com.paka.medicare.domain.entity.Prescription;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.StatutPrescription;
import com.paka.medicare.dto.request.PrescriptionRequest;
import com.paka.medicare.dto.response.PrescriptionResponse;
import com.paka.medicare.mapper.PrescriptionMapper;
import com.paka.medicare.repository.DossierMedicalRepository;
import com.paka.medicare.repository.PrescriptionRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final UtilisateurRepository utilisateurRepository;

    public PrescriptionResponse createPrescription(PrescriptionRequest request) {
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur prescripteur = utilisateurRepository.findById(request.getMedecinPrescripteurId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin prescripteur introuvable : " + request.getMedecinPrescripteurId()));
        Utilisateur pharmacien = null;
        if (request.getPharmacienValidateurId() != null) {
            pharmacien = utilisateurRepository.findById(request.getPharmacienValidateurId())
                    .orElseThrow(() -> new EntityNotFoundException("Pharmacien introuvable : " + request.getPharmacienValidateurId()));
        }
        Prescription prescription = PrescriptionMapper.toEntity(request, dossier, prescripteur, pharmacien);
        Prescription saved = prescriptionRepository.save(prescription);
        return PrescriptionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getAllPrescriptions() {
        return PrescriptionMapper.toResponseList(prescriptionRepository.findAll());
    }

    @Transactional(readOnly = true)
    public PrescriptionResponse getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prescription introuvable avec l'ID : " + id));
        return PrescriptionMapper.toResponse(prescription);
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByDossierId(Long dossierId) {
        return PrescriptionMapper.toResponseList(prescriptionRepository.findByDossierMedicalId(dossierId));
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByMedecinId(Long medecinId) {
        return PrescriptionMapper.toResponseList(prescriptionRepository.findByMedecinPrescripteurId(medecinId));
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByPatientId(Long patientId) {
        return PrescriptionMapper.toResponseList(prescriptionRepository.findByDossierMedicalPatientId(patientId));
    }

    public PrescriptionResponse deliverPrescription(Long prescriptionId, Long pharmacienId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new EntityNotFoundException("Prescription introuvable : " + prescriptionId));
        Utilisateur pharmacien = utilisateurRepository.findById(pharmacienId)
                .orElseThrow(() -> new EntityNotFoundException("Pharmacien introuvable : " + pharmacienId));

        prescription.setPharmacienValidateur(pharmacien);
        prescription.setStatut(StatutPrescription.DELIVREE);
        if (prescription.getLignes() != null) {
            for (LignePrescription ligne : prescription.getLignes()) {
                ligne.setDelivree(true);
            }
        }
        Prescription saved = prescriptionRepository.save(prescription);
        return PrescriptionMapper.toResponse(saved);
    }

    public PrescriptionResponse updatePrescription(Long id, PrescriptionRequest request) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prescription introuvable avec l'ID : " + id));
        DossierMedical dossier = dossierMedicalRepository.findById(request.getDossierMedicalId())
                .orElseThrow(() -> new EntityNotFoundException("Dossier médical introuvable : " + request.getDossierMedicalId()));
        Utilisateur prescripteur = utilisateurRepository.findById(request.getMedecinPrescripteurId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin prescripteur introuvable : " + request.getMedecinPrescripteurId()));
        Utilisateur pharmacien = null;
        if (request.getPharmacienValidateurId() != null) {
            pharmacien = utilisateurRepository.findById(request.getPharmacienValidateurId())
                    .orElseThrow(() -> new EntityNotFoundException("Pharmacien introuvable : " + request.getPharmacienValidateurId()));
        }
        PrescriptionMapper.updateEntity(prescription, request, dossier, prescripteur, pharmacien);
        Prescription saved = prescriptionRepository.save(prescription);
        return PrescriptionMapper.toResponse(saved);
    }

    public void deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new EntityNotFoundException("Prescription introuvable avec l'ID : " + id);
        }
        prescriptionRepository.deleteById(id);
    }
}
