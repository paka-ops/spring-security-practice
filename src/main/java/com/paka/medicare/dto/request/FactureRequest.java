package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutFacture;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FactureRequest {

    @NotBlank(message = "Le numéro de facture est obligatoire")
    private String numeroFacture;

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;

    private Long admissionId;

    @NotNull(message = "Le montant total est obligatoire")
    @PositiveOrZero(message = "Le montant total doit être positif ou nul")
    private BigDecimal montantTotal;

    @NotNull(message = "Le montant payé est obligatoire")
    @PositiveOrZero(message = "Le montant payé doit être positif ou nul")
    private BigDecimal montantPaye;

    @NotNull(message = "Le statut de facture est obligatoire")
    private StatutFacture statut;

    @NotNull(message = "La date d'émission est obligatoire")
    private LocalDate dateEmission;

    @NotNull(message = "La date d'échéance est obligatoire")
    private LocalDate dateEcheance;
}
