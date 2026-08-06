package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutDossier;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DossierMedicalRequest {

    @NotBlank(message = "Le numéro de dossier est obligatoire")
    private String numeroDossier;

    @NotNull(message = "L'identifiant du patient est obligatoire")
    private Long patientId;

    @NotNull(message = "Le statut du dossier est obligatoire")
    private StatutDossier statut;

    @NotNull(message = "La date de création est obligatoire")
    private LocalDateTime dateCreation;

    private String antecedents;
    private String allergies;
    private String groupeSanguin;
}
