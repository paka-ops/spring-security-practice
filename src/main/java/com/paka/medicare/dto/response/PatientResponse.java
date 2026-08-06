package com.paka.medicare.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponse {

    private Long id;
    private String numeroSecuriteSociale;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String adresse;
    private String telephone;
    private String email;
    private Long medecinReferentId;
    private String medecinReferentNomComplet;
    private Long compteUtilisateurId;
}
