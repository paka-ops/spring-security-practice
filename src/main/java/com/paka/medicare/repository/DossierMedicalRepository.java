package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.DossierMedical;
import com.paka.medicare.domain.enumeration.StatutDossier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DossierMedicalRepository extends JpaRepository<DossierMedical, Long> {

    Optional<DossierMedical> findByNumeroDossier(String numeroDossier);

    Optional<DossierMedical> findByPatientId(Long patientId);

    Optional<DossierMedical> findByPatientNumeroSecuriteSociale(String nss);

    List<DossierMedical> findByStatut(StatutDossier statut);

    List<DossierMedical> findByPatientMedecinReferentId(Long medecinId);
}
