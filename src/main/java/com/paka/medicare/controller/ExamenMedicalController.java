package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.dto.request.ExamenMedicalRequest;
import com.paka.medicare.dto.response.ExamenMedicalResponse;
import com.paka.medicare.service.ExamenMedicalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/examens-medicaux")
@RequiredArgsConstructor
@Tag(name = "07. Examens & Laboratoire", description = "Prescription et résultats d'examens (Rôles suggérés : MEDECIN pour prescrire, MEDECIN/INFIRMIER pour résultats)")
public class ExamenMedicalController {

    private final ExamenMedicalService examenMedicalService;

    @PostMapping
    @Operation(summary = "Prescrire ou demander un examen médical")
    public ResponseEntity<ExamenMedicalResponse> createExamen(@Valid @RequestBody ExamenMedicalRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(examenMedicalService.createExamen(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les examens médicaux")
    public ResponseEntity<List<ExamenMedicalResponse>> getAllExamens() {
        return ResponseEntity.ok(examenMedicalService.getAllExamens());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter le résultat d'un examen par ID")
    public ResponseEntity<ExamenMedicalResponse> getExamenById(@PathVariable Long id) {
        return ResponseEntity.ok(examenMedicalService.getExamenById(id));
    }

    @GetMapping("/dossier/{dossierId}")
    @Operation(summary = "Lister les examens d'un dossier médical")
    public ResponseEntity<List<ExamenMedicalResponse>> getExamensByDossierId(@PathVariable Long dossierId) {
        return ResponseEntity.ok(examenMedicalService.getExamensByDossierId(dossierId));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Filtrer les examens par statut")
    public ResponseEntity<List<ExamenMedicalResponse>> getExamensByStatut(@PathVariable StatutExamen statut) {
        return ResponseEntity.ok(examenMedicalService.getExamensByStatut(statut));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un examen (saisie du résultat par le laboratoire)")
    public ResponseEntity<ExamenMedicalResponse> updateExamen(@PathVariable Long id, @Valid @RequestBody ExamenMedicalRequest request) {
        return ResponseEntity.ok(examenMedicalService.updateExamen(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une demande d'examen")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExamen(@PathVariable Long id) {
        examenMedicalService.deleteExamen(id);
    }
}
