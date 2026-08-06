package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.domain.enumeration.TypeExamen;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamenMedicalRequest {

    @NotNull(message = "L'identifiant du dossier médical est obligatoire")
    private Long dossierMedicalId;

    @NotNull(message = "Le type d'examen est obligatoire")
    private TypeExamen typeExamen;

    @NotBlank(message = "Le nom de l'examen est obligatoire")
    private String nomExamen;

    @NotNull(message = "Le médecin demandeur est obligatoire")
    private Long medecinDemandeurId;

    @NotNull(message = "La date de demande est obligatoire")
    private LocalDateTime dateDemande;

    private LocalDateTime dateResultat;

    @NotNull(message = "Le statut est obligatoire")
    private StatutExamen statut;

    private String resultat;
    private String commentaires;
}
