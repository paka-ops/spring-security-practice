package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.NiveauConfidentialite;
import com.paka.medicare.dto.request.ConsultationRequest;
import com.paka.medicare.dto.response.ConsultationResponse;
import com.paka.medicare.service.ConsultationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/consultations")
@RequiredArgsConstructor
@Tag(name = "05. Consultations & Notes Cliniques", description = "Données cliniques sensibles (Rôles suggérés : MEDECIN_CHEF, MEDECIN via ABAC. Interdit aux administratifs et comptables)")
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    @Operation(summary = "Enregistrer une nouvelle consultation médicale")
    public ResponseEntity<ConsultationResponse> createConsultation(@Valid @RequestBody ConsultationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultationService.createConsultation(request));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les consultations")
    public ResponseEntity<List<ConsultationResponse>> getAllConsultations() {
        return ResponseEntity.ok(consultationService.getAllConsultations());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter le compte-rendu d'une consultation par ID")
    public ResponseEntity<ConsultationResponse> getConsultationById(@PathVariable Long id) {
        return ResponseEntity.ok(consultationService.getConsultationById(id));
    }

    @GetMapping("/dossier/{dossierId}")
    @Operation(summary = "Lister les consultations d'un dossier médical")
    public ResponseEntity<List<ConsultationResponse>> getConsultationsByDossierId(@PathVariable Long dossierId) {
        return ResponseEntity.ok(consultationService.getConsultationsByDossierId(dossierId));
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister les consultations effectuées par un médecin")
    public ResponseEntity<List<ConsultationResponse>> getConsultationsByMedecinId(@PathVariable Long medecinId) {
        return ResponseEntity.ok(consultationService.getConsultationsByMedecinId(medecinId));
    }

    @GetMapping("/dossier/{dossierId}/niveau/{niveau}")
    @Operation(summary = "Filtrer les consultations d'un dossier par niveau de confidentialité (STANDARD, STRICT_CONFIDENTIEL, PSYCHIATRIE)")
    public ResponseEntity<List<ConsultationResponse>> getConsultationsByDossierAndNiveau(
            @PathVariable Long dossierId,
            @PathVariable NiveauConfidentialite niveau) {
        return ResponseEntity.ok(consultationService.getConsultationsByDossierAndNiveau(dossierId, niveau));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Lister les consultations pour le portail d'un patient")
    public ResponseEntity<List<ConsultationResponse>> getConsultationsByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(consultationService.getConsultationsByPatientId(patientId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une consultation (interdit si clôturée)")
    public ResponseEntity<ConsultationResponse> updateConsultation(@PathVariable Long id, @Valid @RequestBody ConsultationRequest request) {
        return ResponseEntity.ok(consultationService.updateConsultation(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une consultation")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConsultation(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
    }
}
