package com.paka.medicare.controller;

import com.paka.medicare.dto.request.AccesUrgenceRequest;
import com.paka.medicare.dto.response.AccesUrgenceResponse;
import com.paka.medicare.service.AccesUrgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/acces-urgence")
@RequiredArgsConstructor
@Tag(name = "12. Protocole Brise-Glace (Break-Glass)", description = "Gestion des dérogations d'accès en urgence (Rôles suggérés : MEDECIN pour déclarer, AUDITEUR_SANTE en lecture pour contrôle)")
public class AccesUrgenceController {

    private final AccesUrgenceService accesUrgenceService;

    @PostMapping
    @Operation(summary = "Déclarer un accès d'urgence exceptionnel au dossier d'un patient non assigné")
    public ResponseEntity<AccesUrgenceResponse> declarerAccesUrgence(@Valid @RequestBody AccesUrgenceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accesUrgenceService.declarerAccesUrgence(request));
    }

    @GetMapping
    @Operation(summary = "Lister l'ensemble des déclarations Brise-Glace (audit)")
    public ResponseEntity<List<AccesUrgenceResponse>> getAllAccesUrgence() {
        return ResponseEntity.ok(accesUrgenceService.getAllAccesUrgence());
    }

    @GetMapping("/actifs")
    @Operation(summary = "Lister uniquement les accès d'urgence actuellement actifs")
    public ResponseEntity<List<AccesUrgenceResponse>> getAccesActifs() {
        return ResponseEntity.ok(accesUrgenceService.getAccesActifs());
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Consulter l'historique des accès d'urgence d'un médecin")
    public ResponseEntity<List<AccesUrgenceResponse>> getAccesByMedecin(@PathVariable Long medecinId) {
        return ResponseEntity.ok(accesUrgenceService.getAccesByMedecin(medecinId));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Consulter les accès d'urgence déclenchés sur le dossier d'un patient")
    public ResponseEntity<List<AccesUrgenceResponse>> getAccesByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(accesUrgenceService.getAccesByPatient(patientId));
    }

    @GetMapping("/verifier")
    @Operation(summary = "Vérifier si un médecin a un accès d'urgence actif et non expiré sur un patient (Pivot politique de sécurité ABAC)")
    public ResponseEntity<Map<String, Boolean>> isEmergencyAccessActive(
            @RequestParam Long medecinId,
            @RequestParam Long patientId) {
        boolean active = accesUrgenceService.isEmergencyAccessActive(medecinId, patientId);
        return ResponseEntity.ok(Map.of("accesUrgenceActif", active));
    }

    @PatchMapping("/{id}/revoquer")
    @Operation(summary = "Révoquer manuellement un accès d'urgence avant son expiration")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revoquerAccesUrgence(@PathVariable Long id) {
        accesUrgenceService.revoquerAccesUrgence(id);
    }
}
