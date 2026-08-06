package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.domain.enumeration.TypeExamen;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamenMedicalResponse {

    private Long id;
    private Long dossierMedicalId;
    private TypeExamen typeExamen;
    private String nomExamen;
    private Long medecinDemandeurId;
    private String medecinDemandeurNomComplet;
    private LocalDateTime dateDemande;
    private LocalDateTime dateResultat;
    private StatutExamen statut;
    private String resultat;
    private String commentaires;
}
