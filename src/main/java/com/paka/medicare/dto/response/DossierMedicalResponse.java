package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutDossier;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DossierMedicalResponse {

    private Long id;
    private String numeroDossier;
    private Long patientId;
    private String patientNomComplet;
    private String patientNumeroSecuriteSociale;
    private StatutDossier statut;
    private LocalDateTime dateCreation;
    private String antecedents;
    private String allergies;
    private String groupeSanguin;
}
