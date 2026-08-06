package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.StatutRendezVous;
import com.paka.medicare.dto.request.RendezVousRequest;
import com.paka.medicare.dto.response.RendezVousResponse;
import com.paka.medicare.service.RendezVousService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rendez-vous")
@RequiredArgsConstructor
@Tag(name = "10. Agenda & Rendez-Vous", description = "Planification des consultations (Rôles suggérés : SECRETAIRE_MEDICAL, MEDECIN, PATIENT pour ses propres rdv)")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    @PostMapping
    @Operation(summary = "Planifier un nouveau rendez-vous")
    public ResponseEntity<RendezVousResponse> createRendezVous(@Valid @RequestBody RendezVousRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rendezVousService.createRendezVous(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les rendez-vous")
    public ResponseEntity<List<RendezVousResponse>> getAllRendezVous() {
        return ResponseEntity.ok(rendezVousService.getAllRendezVous());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter le détail d'un rendez-vous")
    public ResponseEntity<RendezVousResponse> getRendezVousById(@PathVariable Long id) {
        return ResponseEntity.ok(rendezVousService.getRendezVousById(id));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Lister les rendez-vous d'un patient")
    public ResponseEntity<List<RendezVousResponse>> getRendezVousByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByPatientId(patientId));
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister l'agenda d'un médecin")
    public ResponseEntity<List<RendezVousResponse>> getRendezVousByMedecinId(@PathVariable Long medecinId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByMedecinId(medecinId));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Filtrer les rendez-vous par statut")
    public ResponseEntity<List<RendezVousResponse>> getRendezVousByStatut(@PathVariable StatutRendezVous statut) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByStatut(statut));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un rendez-vous (replanification, confirmation, annulation)")
    public ResponseEntity<RendezVousResponse> updateRendezVous(@PathVariable Long id, @Valid @RequestBody RendezVousRequest request) {
        return ResponseEntity.ok(rendezVousService.updateRendezVous(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un rendez-vous")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRendezVous(@PathVariable Long id) {
        rendezVousService.deleteRendezVous(id);
    }
}
