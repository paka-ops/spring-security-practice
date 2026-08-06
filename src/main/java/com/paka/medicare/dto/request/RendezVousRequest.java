package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutRendezVous;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RendezVousRequest {

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;

    @NotNull(message = "Le médecin est obligatoire")
    private Long medecinId;

    @NotNull(message = "Le département est obligatoire")
    private Long departementId;

    @NotNull(message = "La date et heure sont obligatoires")
    private LocalDateTime dateHeure;

    @NotNull(message = "La durée est obligatoire")
    @Positive(message = "La durée doit être positive")
    private Integer dureeMinutes;

    @NotNull(message = "Le statut est obligatoire")
    private StatutRendezVous statut;

    @NotBlank(message = "Le motif est obligatoire")
    private String motif;

    private String notes;
}
