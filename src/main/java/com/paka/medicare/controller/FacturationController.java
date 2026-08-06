package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.StatutFacture;
import com.paka.medicare.dto.request.FactureRequest;
import com.paka.medicare.dto.request.PaiementRequest;
import com.paka.medicare.dto.response.FactureResponse;
import com.paka.medicare.dto.response.PaiementResponse;
import com.paka.medicare.service.FacturationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/facturation")
@RequiredArgsConstructor
@Tag(name = "11. Facturation & Comptabilité", description = "Données financières hospitalières (Rôles suggérés : COMPTABLE_FACTURATION en écriture, PATIENT pour ses factures. Interdit aux soignants)")
public class FacturationController {

    private final FacturationService facturationService;

    // Endpoints Factures

    @PostMapping("/factures")
    @Operation(summary = "Émettre une nouvelle facture de séjour ou de soin")
    public ResponseEntity<FactureResponse> createFacture(@Valid @RequestBody FactureRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facturationService.createFacture(request));
    }

    @GetMapping("/factures")
    @Operation(summary = "Lister toutes les factures")
    public ResponseEntity<List<FactureResponse>> getAllFactures() {
        return ResponseEntity.ok(facturationService.getAllFactures());
    }

    @GetMapping("/factures/{id}")
    @Operation(summary = "Consulter le détail d'une facture par son ID")
    public ResponseEntity<FactureResponse> getFactureById(@PathVariable Long id) {
        return ResponseEntity.ok(facturationService.getFactureById(id));
    }

    @GetMapping("/factures/numero/{numeroFacture}")
    @Operation(summary = "Rechercher une facture par numéro de pièce")
    public ResponseEntity<FactureResponse> getFactureByNumero(@PathVariable String numeroFacture) {
        return ResponseEntity.ok(facturationService.getFactureByNumero(numeroFacture));
    }

    @GetMapping("/factures/patient/{patientId}")
    @Operation(summary = "Lister les factures d'un patient (portail patient)")
    public ResponseEntity<List<FactureResponse>> getFacturesByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(facturationService.getFacturesByPatientId(patientId));
    }

    @GetMapping("/factures/statut/{statut}")
    @Operation(summary = "Filtrer les factures par statut (PAYEE, EN_LITIGE, etc.)")
    public ResponseEntity<List<FactureResponse>> getFacturesByStatut(@PathVariable StatutFacture statut) {
        return ResponseEntity.ok(facturationService.getFacturesByStatut(statut));
    }

    @PutMapping("/factures/{id}")
    @Operation(summary = "Mettre à jour une facture")
    public ResponseEntity<FactureResponse> updateFacture(@PathVariable Long id, @Valid @RequestBody FactureRequest request) {
        return ResponseEntity.ok(facturationService.updateFacture(id, request));
    }

    @DeleteMapping("/factures/{id}")
    @Operation(summary = "Supprimer une facture brouillon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFacture(@PathVariable Long id) {
        facturationService.deleteFacture(id);
    }

    // Endpoints Paiements

    @PostMapping("/paiements")
    @Operation(summary = "Enregistrer un paiement (Assurance, Sécurité Sociale ou CB patient)")
    public ResponseEntity<PaiementResponse> enregistrerPaiement(@Valid @RequestBody PaiementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facturationService.enregistrerPaiement(request));
    }

    @GetMapping("/paiements/facture/{factureId}")
    @Operation(summary = "Lister l'historique des paiements d'une facture")
    public ResponseEntity<List<PaiementResponse>> getPaiementsByFacture(@PathVariable Long factureId) {
        return ResponseEntity.ok(facturationService.getPaiementsByFacture(factureId));
    }
}
