package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.StatutAdmission;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmissionRequest {

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;

    @NotNull(message = "Le département est obligatoire")
    private Long departementId;

    @NotNull(message = "Le médecin responsable est obligatoire")
    private Long medecinResponsableId;

    @NotNull(message = "La date d'entrée est obligatoire")
    private LocalDateTime dateEntree;

    private LocalDateTime dateSortiePrevue;
    private LocalDateTime dateSortieReelle;
    private String numeroChambre;
    private String numeroLit;

    @NotNull(message = "Le statut de l'admission est obligatoire")
    private StatutAdmission statut;

    private String motifAdmission;
}
