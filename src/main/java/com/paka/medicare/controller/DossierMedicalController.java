package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.StatutDossier;
import com.paka.medicare.dto.request.DossierMedicalRequest;
import com.paka.medicare.dto.response.DossierMedicalResponse;
import com.paka.medicare.service.DossierMedicalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dossiers-medicaux")
@RequiredArgsConstructor
@Tag(name = "04. Dossiers Médicaux (DME)", description = "Gestion des dossiers médicaux électroniques (Rôles suggérés : MEDECIN_CHEF, MEDECIN pour ses patients assignés, INFIRMIER en lecture, PATIENT pour soi-même)")
public class DossierMedicalController {

    private final DossierMedicalService dossierMedicalService;

    @PostMapping
    @Operation(summary = "Ouvrir un nouveau dossier médical")
    public ResponseEntity<DossierMedicalResponse> createDossier(@Valid @RequestBody DossierMedicalRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dossierMedicalService.createDossier(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les dossiers médicaux")
    public ResponseEntity<List<DossierMedicalResponse>> getAllDossiers() {
        return ResponseEntity.ok(dossierMedicalService.getAllDossiers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un dossier médical par son ID")
    public ResponseEntity<DossierMedicalResponse> getDossierById(@PathVariable Long id) {
        return ResponseEntity.ok(dossierMedicalService.getDossierById(id));
    }

    @GetMapping("/numero/{numeroDossier}")
    @Operation(summary = "Rechercher un dossier par son numéro unique")
    public ResponseEntity<DossierMedicalResponse> getDossierByNumero(@PathVariable String numeroDossier) {
        return ResponseEntity.ok(dossierMedicalService.getDossierByNumero(numeroDossier));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Consulter le dossier médical d'un patient par son ID patient")
    public ResponseEntity<DossierMedicalResponse> getDossierByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(dossierMedicalService.getDossierByPatientId(patientId));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Filtrer les dossiers par statut (ACTIF, ARCHIVE, etc.)")
    public ResponseEntity<List<DossierMedicalResponse>> getDossiersByStatut(@PathVariable StatutDossier statut) {
        return ResponseEntity.ok(dossierMedicalService.getDossiersByStatut(statut));
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister les dossiers des patients d'un médecin référent")
    public ResponseEntity<List<DossierMedicalResponse>> getDossiersByMedecinReferent(@PathVariable Long medecinId) {
        return ResponseEntity.ok(dossierMedicalService.getDossiersByMedecinReferent(medecinId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un dossier médical")
    public ResponseEntity<DossierMedicalResponse> updateDossier(@PathVariable Long id, @Valid @RequestBody DossierMedicalRequest request) {
        return ResponseEntity.ok(dossierMedicalService.updateDossier(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un dossier médical")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDossier(@PathVariable Long id) {
        dossierMedicalService.deleteDossier(id);
    }
}
