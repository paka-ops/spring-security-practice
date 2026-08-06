package com.paka.medicare.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRequest {

    @NotBlank(message = "Le numéro de sécurité sociale est obligatoire")
    @Size(min = 15, max = 15, message = "Le NSS doit faire exactement 15 caractères")
    private String numeroSecuriteSociale;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    private LocalDate dateNaissance;

    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    private String telephone;

    @Email(message = "Format d'email invalide")
    private String email;

    private Long medecinReferentId;

    private Long compteUtilisateurId;
}
