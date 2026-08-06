package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.ExamenMedical;
import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.domain.enumeration.TypeExamen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamenMedicalRepository extends JpaRepository<ExamenMedical, Long> {

    List<ExamenMedical> findByDossierMedicalId(Long dossierMedicalId);

    List<ExamenMedical> findByMedecinDemandeurId(Long medecinId);

    List<ExamenMedical> findByStatut(StatutExamen statut);

    List<ExamenMedical> findByTypeExamen(TypeExamen typeExamen);
}
