package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Facture;
import com.paka.medicare.domain.enumeration.StatutFacture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FactureRepository extends JpaRepository<Facture, Long> {

    Optional<Facture> findByNumeroFacture(String numeroFacture);

    List<Facture> findByPatientId(Long patientId);

    List<Facture> findByAdmissionId(Long admissionId);

    List<Facture> findByStatut(StatutFacture statut);
}
