package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByNumeroSecuriteSociale(String numeroSecuriteSociale);

    Optional<Patient> findByEmail(String email);

    List<Patient> findByMedecinReferentId(Long medecinReferentId);

    Optional<Patient> findByCompteUtilisateurId(Long compteUtilisateurId);
}
