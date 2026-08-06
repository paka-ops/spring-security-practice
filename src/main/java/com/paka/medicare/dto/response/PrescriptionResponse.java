package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutPrescription;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionResponse {

    private Long id;
    private Long dossierMedicalId;
    private Long medecinPrescripteurId;
    private String medecinPrescripteurNomComplet;
    private LocalDateTime datePrescription;
    private StatutPrescription statut;
    private String observations;
    private Long pharmacienValidateurId;
    private String pharmacienValidateurNomComplet;
    private List<LignePrescriptionResponse> lignes;
}
