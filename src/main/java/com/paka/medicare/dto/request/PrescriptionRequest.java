package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutPrescription;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionRequest {

    @NotNull(message = "L'identifiant du dossier médical est obligatoire")
    private Long dossierMedicalId;

    @NotNull(message = "Le médecin prescripteur est obligatoire")
    private Long medecinPrescripteurId;

    @NotNull(message = "La date est obligatoire")
    private LocalDateTime datePrescription;

    @NotNull(message = "Le statut est obligatoire")
    private StatutPrescription statut;

    private String observations;

    private Long pharmacienValidateurId;

    @Valid
    private List<LignePrescriptionRequest> lignes;
}
