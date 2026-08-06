package com.paka.medicare.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstanteVitaleRequest {

    @NotNull(message = "Le dossier médical est obligatoire")
    private Long dossierMedicalId;

    @NotNull(message = "L'infirmier est obligatoire")
    private Long infirmierId;

    @NotNull(message = "La date de prise est obligatoire")
    private LocalDateTime datePrise;

    private String tensionArterielle;
    private Integer frequenceCardiaque;
    private Double temperature;
    private Integer saturationOxygene;
    private Double poidsKg;
    private String remarques;
}
