package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Admission;
import com.paka.medicare.domain.entity.Facture;
import com.paka.medicare.domain.entity.Paiement;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.StatutFacture;
import com.paka.medicare.dto.request.FactureRequest;
import com.paka.medicare.dto.request.PaiementRequest;
import com.paka.medicare.dto.response.FactureResponse;
import com.paka.medicare.dto.response.PaiementResponse;
import com.paka.medicare.mapper.FactureMapper;
import com.paka.medicare.mapper.PaiementMapper;
import com.paka.medicare.repository.AdmissionRepository;
import com.paka.medicare.repository.FactureRepository;
import com.paka.medicare.repository.PaiementRepository;
import com.paka.medicare.repository.PatientRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FacturationService {

    private final FactureRepository factureRepository;
    private final PaiementRepository paiementRepository;
    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;
    private final UtilisateurRepository utilisateurRepository;

    public FactureResponse createFacture(FactureRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Admission admission = null;
        if (request.getAdmissionId() != null) {
            admission = admissionRepository.findById(request.getAdmissionId())
                    .orElseThrow(() -> new EntityNotFoundException("Admission introuvable : " + request.getAdmissionId()));
        }
        Facture facture = FactureMapper.toEntity(request, patient, admission);
        Facture saved = factureRepository.save(facture);
        return FactureMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<FactureResponse> getAllFactures() {
        return FactureMapper.toResponseList(factureRepository.findAll());
    }

    @Transactional(readOnly = true)
    public FactureResponse getFactureById(Long id) {
        Facture facture = factureRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Facture introuvable avec l'ID : " + id));
        return FactureMapper.toResponse(facture);
    }

    @Transactional(readOnly = true)
    public FactureResponse getFactureByNumero(String numeroFacture) {
        Facture facture = factureRepository.findByNumeroFacture(numeroFacture)
                .orElseThrow(() -> new EntityNotFoundException("Facture introuvable : " + numeroFacture));
        return FactureMapper.toResponse(facture);
    }

    @Transactional(readOnly = true)
    public List<FactureResponse> getFacturesByPatientId(Long patientId) {
        return FactureMapper.toResponseList(factureRepository.findByPatientId(patientId));
    }

    @Transactional(readOnly = true)
    public List<FactureResponse> getFacturesByStatut(StatutFacture statut) {
        return FactureMapper.toResponseList(factureRepository.findByStatut(statut));
    }

    public FactureResponse updateFacture(Long id, FactureRequest request) {
        Facture facture = factureRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Facture introuvable avec l'ID : " + id));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Admission admission = null;
        if (request.getAdmissionId() != null) {
            admission = admissionRepository.findById(request.getAdmissionId())
                    .orElseThrow(() -> new EntityNotFoundException("Admission introuvable : " + request.getAdmissionId()));
        }
        FactureMapper.updateEntity(facture, request, patient, admission);
        Facture saved = factureRepository.save(facture);
        return FactureMapper.toResponse(saved);
    }

    public void deleteFacture(Long id) {
        if (!factureRepository.existsById(id)) {
            throw new EntityNotFoundException("Facture introuvable avec l'ID : " + id);
        }
        factureRepository.deleteById(id);
    }

    // Gestion des Paiements

    public PaiementResponse enregistrerPaiement(PaiementRequest request) {
        Facture facture = factureRepository.findById(request.getFactureId())
                .orElseThrow(() -> new EntityNotFoundException("Facture introuvable : " + request.getFactureId()));
        Utilisateur comptable = null;
        if (request.getValideParId() != null) {
            comptable = utilisateurRepository.findById(request.getValideParId())
                    .orElseThrow(() -> new EntityNotFoundException("Comptable introuvable : " + request.getValideParId()));
        }
        Paiement paiement = PaiementMapper.toEntity(request, facture, comptable);
        Paiement saved = paiementRepository.save(paiement);

        BigDecimal montantPayeActuel = facture.getMontantPaye() != null ? facture.getMontantPaye() : BigDecimal.ZERO;
        BigDecimal nouveauTotalPaye = montantPayeActuel.add(saved.getMontant());
        facture.setMontantPaye(nouveauTotalPaye);

        if (nouveauTotalPaye.compareTo(facture.getMontantTotal()) >= 0) {
            facture.setStatut(StatutFacture.PAYEE);
        } else if (nouveauTotalPaye.compareTo(BigDecimal.ZERO) > 0) {
            facture.setStatut(StatutFacture.PARTIELLEMENT_PAYEE);
        }
        factureRepository.save(facture);

        return PaiementMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PaiementResponse> getPaiementsByFacture(Long factureId) {
        return PaiementMapper.toResponseList(paiementRepository.findByFactureId(factureId));
    }
}
