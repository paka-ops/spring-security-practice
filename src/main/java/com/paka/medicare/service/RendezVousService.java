package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.entity.Patient;
import com.paka.medicare.domain.entity.RendezVous;
import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.StatutRendezVous;
import com.paka.medicare.dto.request.RendezVousRequest;
import com.paka.medicare.dto.response.RendezVousResponse;
import com.paka.medicare.mapper.RendezVousMapper;
import com.paka.medicare.repository.DepartementRepository;
import com.paka.medicare.repository.PatientRepository;
import com.paka.medicare.repository.RendezVousRepository;
import com.paka.medicare.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final PatientRepository patientRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final DepartementRepository departementRepository;

    public RendezVousResponse createRendezVous(RendezVousRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable : " + request.getMedecinId()));
        Departement departement = departementRepository.findById(request.getDepartementId())
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        RendezVous rendezVous = RendezVousMapper.toEntity(request, patient, medecin, departement);
        RendezVous saved = rendezVousRepository.save(rendezVous);
        return RendezVousMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponse> getAllRendezVous() {
        return RendezVousMapper.toResponseList(rendezVousRepository.findAll());
    }

    @Transactional(readOnly = true)
    public RendezVousResponse getRendezVousById(Long id) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rendez-vous introuvable avec l'ID : " + id));
        return RendezVousMapper.toResponse(rendezVous);
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponse> getRendezVousByPatientId(Long patientId) {
        return RendezVousMapper.toResponseList(rendezVousRepository.findByPatientId(patientId));
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponse> getRendezVousByMedecinId(Long medecinId) {
        return RendezVousMapper.toResponseList(rendezVousRepository.findByMedecinId(medecinId));
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponse> getRendezVousByStatut(StatutRendezVous statut) {
        return RendezVousMapper.toResponseList(rendezVousRepository.findByStatut(statut));
    }

    public RendezVousResponse updateRendezVous(Long id, RendezVousRequest request) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rendez-vous introuvable avec l'ID : " + id));
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable : " + request.getPatientId()));
        Utilisateur medecin = utilisateurRepository.findById(request.getMedecinId())
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable : " + request.getMedecinId()));
        Departement departement = departementRepository.findById(request.getDepartementId())
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable : " + request.getDepartementId()));
        RendezVousMapper.updateEntity(rendezVous, request, patient, medecin, departement);
        RendezVous saved = rendezVousRepository.save(rendezVous);
        return RendezVousMapper.toResponse(saved);
    }

    public void deleteRendezVous(Long id) {
        if (!rendezVousRepository.existsById(id)) {
            throw new EntityNotFoundException("Rendez-vous introuvable avec l'ID : " + id);
        }
        rendezVousRepository.deleteById(id);
    }
}
