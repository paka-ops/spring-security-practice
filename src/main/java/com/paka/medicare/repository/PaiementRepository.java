package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByFactureId(Long factureId);

    List<Paiement> findByValideParId(Long comptableId);
}
