package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.StatutRendezVous;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RendezVousResponse {

    private Long id;
    private Long patientId;
    private String patientNomComplet;
    private Long medecinId;
    private String medecinNomComplet;
    private Long departementId;
    private String departementNom;
    private LocalDateTime dateHeure;
    private Integer dureeMinutes;
    private StatutRendezVous statut;
    private String motif;
    private String notes;
}
