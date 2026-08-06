package com.paka.medicare.dto.request;

import com.paka.medicare.domain.enumeration.SpecialiteMedicale;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartementRequest {

    @NotBlank(message = "Le nom du département est obligatoire")
    private String nom;

    @NotNull(message = "La spécialité est obligatoire")
    private SpecialiteMedicale specialite;

    @NotBlank(message = "Le bâtiment est obligatoire")
    private String batiment;

    private String description;

    @PositiveOrZero(message = "La capacité en lits doit être positive ou nulle")
    private Integer capaciteLits;
}
