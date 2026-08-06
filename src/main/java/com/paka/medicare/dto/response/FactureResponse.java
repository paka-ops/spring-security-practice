package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutFacture;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FactureResponse {

    private Long id;
    private String numeroFacture;
    private Long patientId;
    private String patientNomComplet;
    private Long admissionId;
    private BigDecimal montantTotal;
    private BigDecimal montantPaye;
    private BigDecimal soldeRestant;
    private StatutFacture statut;
    private LocalDate dateEmission;
    private LocalDate dateEcheance;
}
