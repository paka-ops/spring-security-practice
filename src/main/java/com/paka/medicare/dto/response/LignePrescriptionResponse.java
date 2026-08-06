package com.paka.medicare.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LignePrescriptionResponse {

    private Long id;
    private String nomMedicament;
    private String dosage;
    private String frequence;
    private Integer dureeJours;
    private Boolean delivree;
}
