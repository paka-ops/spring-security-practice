package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Prescription;
import com.paka.medicare.domain.enumeration.StatutPrescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByDossierMedicalId(Long dossierMedicalId);

    List<Prescription> findByMedecinPrescripteurId(Long medecinId);

    List<Prescription> findByPharmacienValidateurId(Long pharmacienId);

    List<Prescription> findByStatut(StatutPrescription statut);

    List<Prescription> findByDossierMedicalPatientId(Long patientId);
}
