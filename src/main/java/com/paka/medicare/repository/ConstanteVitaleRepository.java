package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.ConstanteVitale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConstanteVitaleRepository extends JpaRepository<ConstanteVitale, Long> {

    List<ConstanteVitale> findByDossierMedicalIdOrderByDatePriseDesc(Long dossierMedicalId);

    List<ConstanteVitale> findByInfirmierId(Long infirmierId);
}
