package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutAdmission;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmissionResponse {

    private Long id;
    private Long patientId;
    private String patientNomComplet;
    private Long departementId;
    private String departementNom;
    private Long medecinResponsableId;
    private String medecinResponsableNomComplet;
    private LocalDateTime dateEntree;
    private LocalDateTime dateSortiePrevue;
    private LocalDateTime dateSortieReelle;
    private String numeroChambre;
    private String numeroLit;
    private StatutAdmission statut;
    private String motifAdmission;
}
