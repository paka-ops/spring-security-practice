package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultationRequest {

    @NotNull(message = "Le dossier médical est obligatoire")
    private Long dossierMedicalId;

    @NotNull(message = "Le médecin est obligatoire")
    private Long medecinId;

    @NotNull(message = "La date de consultation est obligatoire")
    private LocalDateTime dateConsultation;

    @NotBlank(message = "Le motif est obligatoire")
    private String motif;

    private String diagnostic;
    private String observations;

    @NotNull(message = "Le niveau de confidentialité est obligatoire")
    private NiveauConfidentialite niveauConfidentialite;

    @NotNull(message = "Le statut de clôture est obligatoire")
    private Boolean cloturee;
}
