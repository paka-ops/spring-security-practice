package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Admission;
import com.paka.medicare.domain.enumeration.StatutAdmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, Long> {

    List<Admission> findByPatientId(Long patientId);

    List<Admission> findByDepartementId(Long departementId);

    List<Admission> findByMedecinResponsableId(Long medecinId);

    List<Admission> findByStatut(StatutAdmission statut);
}
