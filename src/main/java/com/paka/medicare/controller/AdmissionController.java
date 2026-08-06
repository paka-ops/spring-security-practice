package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.StatutAdmission;
import com.paka.medicare.dto.request.AdmissionRequest;
import com.paka.medicare.dto.response.AdmissionResponse;
import com.paka.medicare.service.AdmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admissions")
@RequiredArgsConstructor
@Tag(name = "09. Admissions & Hospitalisation", description = "Gestion des séjours hospitaliers et lits (Rôles suggérés : SECRETAIRE_MEDICAL, INFIRMIER, MEDECIN)")
public class AdmissionController {

    private final AdmissionService admissionService;

    @PostMapping
    @Operation(summary = "Enregistrer une admission hospitalière")
    public ResponseEntity<AdmissionResponse> createAdmission(@Valid @RequestBody AdmissionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(admissionService.createAdmission(request));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les admissions")
    public ResponseEntity<List<AdmissionResponse>> getAllAdmissions() {
        return ResponseEntity.ok(admissionService.getAllAdmissions());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une admission par son ID")
    public ResponseEntity<AdmissionResponse> getAdmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(admissionService.getAdmissionById(id));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Lister les hospitalisations d'un patient")
    public ResponseEntity<List<AdmissionResponse>> getAdmissionsByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(admissionService.getAdmissionsByPatientId(patientId));
    }

    @GetMapping("/departement/{departementId}")
    @Operation(summary = "Lister les patients admis dans un département")
    public ResponseEntity<List<AdmissionResponse>> getAdmissionsByDepartementId(@PathVariable Long departementId) {
        return ResponseEntity.ok(admissionService.getAdmissionsByDepartementId(departementId));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Filtrer les admissions par statut (ADMIS, TRANSFERE, SORTI, etc.)")
    public ResponseEntity<List<AdmissionResponse>> getAdmissionsByStatut(@PathVariable StatutAdmission statut) {
        return ResponseEntity.ok(admissionService.getAdmissionsByStatut(statut));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une admission (ex: transfert de chambre)")
    public ResponseEntity<AdmissionResponse> updateAdmission(@PathVariable Long id, @Valid @RequestBody AdmissionRequest request) {
        return ResponseEntity.ok(admissionService.updateAdmission(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une admission")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAdmission(@PathVariable Long id) {
        admissionService.deleteAdmission(id);
    }
}
