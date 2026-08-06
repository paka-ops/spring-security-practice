package com.paka.medicare.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccesUrgenceRequest {

    @NotNull(message = "Le médecin est obligatoire")
    private Long medecinId;

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDateTime dateDebut;

    @NotNull(message = "La date d'expiration est obligatoire")
    private LocalDateTime dateExpiration;

    @NotBlank(message = "Le motif d'urgence est obligatoire")
    private String motifUrgence;

    @NotNull(message = "L'état actif est obligatoire")
    private Boolean actif;

    @NotNull(message = "L'état de justification est obligatoire")
    private Boolean justifie;

    private String adresseIp;
}
