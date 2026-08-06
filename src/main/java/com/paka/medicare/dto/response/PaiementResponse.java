package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.ModePaiement;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementResponse {

    private Long id;
    private Long factureId;
    private String numeroFacture;
    private BigDecimal montant;
    private ModePaiement modePaiement;
    private LocalDateTime datePaiement;
    private String referencePaiement;
    private Long valideParId;
    private String valideParNomComplet;
}
