package com.paka.medicare.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LignePrescriptionRequest {

    @NotBlank(message = "Le nom du médicament est obligatoire")
    private String nomMedicament;

    @NotBlank(message = "Le dosage est obligatoire")
    private String dosage;

    @NotBlank(message = "La fréquence est obligatoire")
    private String frequence;

    @NotNull(message = "La durée est obligatoire")
    @Positive(message = "La durée en jours doit être positive")
    private Integer dureeJours;

    private Boolean delivree;
}
