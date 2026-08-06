package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.AccesUrgence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccesUrgenceRepository extends JpaRepository<AccesUrgence, Long> {

    List<AccesUrgence> findByMedecinId(Long medecinId);

    List<AccesUrgence> findByPatientId(Long patientId);

    List<AccesUrgence> findByActifTrue();

    /**
     * Recherche un accès d'urgence actif et non expiré pour un médecin et un patient donnés.
     * Pivot critique pour l'implémentation de la politique de sécurité Brise-Glace (Break-Glass).
     */
    Optional<AccesUrgence> findFirstByMedecinIdAndPatientIdAndActifTrueAndDateExpirationAfter(Long medecinId, Long patientId, LocalDateTime maintenant);
}
