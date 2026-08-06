package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.SpecialiteMedicale;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartementResponse {

    private Long id;
    private String nom;
    private SpecialiteMedicale specialite;
    private String batiment;
    private String description;
    private Integer capaciteLits;
}
