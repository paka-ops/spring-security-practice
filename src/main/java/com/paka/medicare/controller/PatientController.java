package com.paka.medicare.controller;

import com.paka.medicare.dto.request.PatientRequest;
import com.paka.medicare.dto.response.PatientResponse;
import com.paka.medicare.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Tag(name = "03. Patients & Identito-Vigilance", description = "Gestion administrative des patients (Rôles suggérés : SECRETAIRE_MEDICAL, PATIENT pour soi-même, MEDECIN via ABAC)")
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    @Operation(summary = "Inscrire un nouveau patient")
    public ResponseEntity<PatientResponse> createPatient(@Valid @RequestBody PatientRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.createPatient(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les patients")
    public ResponseEntity<List<PatientResponse>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter la fiche administrative d'un patient par son ID")
    public ResponseEntity<PatientResponse> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @GetMapping("/nss/{nss}")
    @Operation(summary = "Rechercher un patient par son Numéro de Sécurité Sociale (15 chiffres)")
    public ResponseEntity<PatientResponse> getPatientByNss(@PathVariable String nss) {
        return ResponseEntity.ok(patientService.getPatientByNss(nss));
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister les patients affectés à un médecin référent (pivot ABAC)")
    public ResponseEntity<List<PatientResponse>> getPatientsByMedecinReferent(@PathVariable Long medecinId) {
        return ResponseEntity.ok(patientService.getPatientsByMedecinReferent(medecinId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour les informations d'un patient")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable Long id, @Valid @RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientService.updatePatient(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un dossier patient")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
    }
}
