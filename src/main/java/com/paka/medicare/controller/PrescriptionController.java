package com.paka.medicare.controller;

import com.paka.medicare.dto.request.PrescriptionRequest;
import com.paka.medicare.dto.response.PrescriptionResponse;
import com.paka.medicare.service.PrescriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prescriptions")
@RequiredArgsConstructor
@Tag(name = "06. Prescriptions & Pharmacie", description = "Gestion des ordonnances et délivrance des médicaments (Rôles suggérés : MEDECIN pour créer, PHARMACIEN pour délivrer - SoD obligatoire)")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    @Operation(summary = "Émettre une prescription médicamenteuse (Médecin)")
    public ResponseEntity<PrescriptionResponse> createPrescription(@Valid @RequestBody PrescriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prescriptionService.createPrescription(request));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les prescriptions")
    public ResponseEntity<List<PrescriptionResponse>> getAllPrescriptions() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptions());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une prescription par son ID")
    public ResponseEntity<PrescriptionResponse> getPrescriptionById(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(id));
    }

    @GetMapping("/dossier/{dossierId}")
    @Operation(summary = "Lister les prescriptions d'un dossier médical")
    public ResponseEntity<List<PrescriptionResponse>> getPrescriptionsByDossierId(@PathVariable Long dossierId) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionsByDossierId(dossierId));
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister les prescriptions émises par un médecin")
    public ResponseEntity<List<PrescriptionResponse>> getPrescriptionsByMedecinId(@PathVariable Long medecinId) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionsByMedecinId(medecinId));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Lister les prescriptions d'un patient (portail patient)")
    public ResponseEntity<List<PrescriptionResponse>> getPrescriptionsByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionsByPatientId(patientId));
    }

    @PatchMapping("/{prescriptionId}/delivrer")
    @Operation(summary = "Valider la délivrance d'une prescription en pharmacie (Pharmacien - SoD)")
    public ResponseEntity<PrescriptionResponse> deliverPrescription(
            @PathVariable Long prescriptionId,
            @RequestParam Long pharmacienId) {
        return ResponseEntity.ok(prescriptionService.deliverPrescription(prescriptionId, pharmacienId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une prescription")
    public ResponseEntity<PrescriptionResponse> updatePrescription(@PathVariable Long id, @Valid @RequestBody PrescriptionRequest request) {
        return ResponseEntity.ok(prescriptionService.updatePrescription(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une prescription")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrescription(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
    }
}
