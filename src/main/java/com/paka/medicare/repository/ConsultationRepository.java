package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Consultation;
import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    List<Consultation> findByDossierMedicalId(Long dossierMedicalId);

    List<Consultation> findByMedecinId(Long medecinId);

    List<Consultation> findByDossierMedicalIdAndNiveauConfidentialite(Long dossierId, NiveauConfidentialite niveau);

    List<Consultation> findByDossierMedicalPatientId(Long patientId);
}
