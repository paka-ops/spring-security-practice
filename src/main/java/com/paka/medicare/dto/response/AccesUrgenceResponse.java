package com.paka.medicare.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccesUrgenceResponse {

    private Long id;
    private Long medecinId;
    private String medecinNomComplet;
    private Long patientId;
    private String patientNomComplet;
    private LocalDateTime dateDebut;
    private LocalDateTime dateExpiration;
    private String motifUrgence;
    private Boolean actif;
    private Boolean justifie;
    private String adresseIp;
}
