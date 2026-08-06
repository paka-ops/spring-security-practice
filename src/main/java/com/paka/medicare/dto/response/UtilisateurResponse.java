package com.paka.medicare.dto.response;

import com.paka.medicare.domain.enumeration.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtilisateurResponse {

    private Long id;
    private String email;
    private String nom;
    private String prenom;
    private Role role;
    private Boolean actif;
    private Long departementId;
    private String departementNom;
    private String telephone;
    private String matricule;
}
