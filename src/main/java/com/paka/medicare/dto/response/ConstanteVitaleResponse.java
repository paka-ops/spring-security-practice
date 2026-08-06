package com.paka.medicare.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstanteVitaleResponse {

    private Long id;
    private Long dossierMedicalId;
    private Long infirmierId;
    private String infirmierNomComplet;
    private LocalDateTime datePrise;
    private String tensionArterielle;
    private Integer frequenceCardiaque;
    private Double temperature;
    private Integer saturationOxygene;
    private Double poidsKg;
    private String remarques;
}
