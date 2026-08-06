package com.paka.medicare.controller;

import com.paka.medicare.dto.request.ConstanteVitaleRequest;
import com.paka.medicare.dto.response.ConstanteVitaleResponse;
import com.paka.medicare.service.ConstanteVitaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/constantes-vitales")
@RequiredArgsConstructor
@Tag(name = "08. Constantes Vitales & Soins", description = "Relevés de constantes par l'équipe soignante (Rôles suggérés : INFIRMIER pour saisir, MEDECIN/INFIRMIER pour consulter)")
public class ConstanteVitaleController {

    private final ConstanteVitaleService constanteVitaleService;

    @PostMapping
    @Operation(summary = "Saisir une nouvelle prise de constantes vitales")
    public ResponseEntity<ConstanteVitaleResponse> createConstante(@Valid @RequestBody ConstanteVitaleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(constanteVitaleService.createConstante(request));
    }

    @GetMapping
    @Operation(summary = "Lister toutes les constantes enregistrées")
    public ResponseEntity<List<ConstanteVitaleResponse>> getAllConstantes() {
        return ResponseEntity.ok(constanteVitaleService.getAllConstantes());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un relevé de constantes par ID")
    public ResponseEntity<ConstanteVitaleResponse> getConstanteById(@PathVariable Long id) {
        return ResponseEntity.ok(constanteVitaleService.getConstanteById(id));
    }

    @GetMapping("/dossier/{dossierId}")
    @Operation(summary = "Lister l'historique des constantes d'un patient par ordre chronologique décroissant")
    public ResponseEntity<List<ConstanteVitaleResponse>> getConstantesByDossierId(@PathVariable Long dossierId) {
        return ResponseEntity.ok(constanteVitaleService.getConstantesByDossierId(dossierId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un relevé de constantes")
    public ResponseEntity<ConstanteVitaleResponse> updateConstante(@PathVariable Long id, @Valid @RequestBody ConstanteVitaleRequest request) {
        return ResponseEntity.ok(constanteVitaleService.updateConstante(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un relevé de constantes")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConstante(@PathVariable Long id) {
        constanteVitaleService.deleteConstante(id);
    }
}
