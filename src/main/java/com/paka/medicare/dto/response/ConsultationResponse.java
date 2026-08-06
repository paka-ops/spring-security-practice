package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultationResponse {

    private Long id;
    private Long dossierMedicalId;
    private Long medecinId;
    private String medecinNomComplet;
    private LocalDateTime dateConsultation;
    private String motif;
    private String diagnostic;
    private String observations;
    private NiveauConfidentialite niveauConfidentialite;
    private Boolean cloturee;
}
