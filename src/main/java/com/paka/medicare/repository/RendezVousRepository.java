package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.RendezVous;
import com.paka.medicare.domain.enumeration.StatutRendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    List<RendezVous> findByPatientId(Long patientId);

    List<RendezVous> findByMedecinId(Long medecinId);

    List<RendezVous> findByDepartementId(Long departementId);

    List<RendezVous> findByStatut(StatutRendezVous statut);

    List<RendezVous> findByMedecinIdAndDateHeureBetween(Long medecinId, LocalDateTime debut, LocalDateTime fin);
}
