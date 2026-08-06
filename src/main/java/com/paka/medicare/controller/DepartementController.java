package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.SpecialiteMedicale;
import com.paka.medicare.dto.request.DepartementRequest;
import com.paka.medicare.dto.response.DepartementResponse;
import com.paka.medicare.service.DepartementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departements")
@RequiredArgsConstructor
@Tag(name = "01. Départements Hospitaliers", description = "Gestion de l'infrastructure et des services (Rôles suggérés : ADMIN_IT, DIRECTEUR_MEDICAL)")
public class DepartementController {

    private final DepartementService departementService;

    @PostMapping
    @Operation(summary = "Créer un nouveau département")
    public ResponseEntity<DepartementResponse> createDepartement(@Valid @RequestBody DepartementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departementService.createDepartement(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les départements")
    public ResponseEntity<List<DepartementResponse>> getAllDepartements() {
        return ResponseEntity.ok(departementService.getAllDepartements());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un département par son ID")
    public ResponseEntity<DepartementResponse> getDepartementById(@PathVariable Long id) {
        return ResponseEntity.ok(departementService.getDepartementById(id));
    }

    @GetMapping("/specialite/{specialite}")
    @Operation(summary = "Filtrer les départements par spécialité médicale")
    public ResponseEntity<List<DepartementResponse>> getDepartementsBySpecialite(@PathVariable SpecialiteMedicale specialite) {
        return ResponseEntity.ok(departementService.getDepartementsBySpecialite(specialite));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un département")
    public ResponseEntity<DepartementResponse> updateDepartement(@PathVariable Long id, @Valid @RequestBody DepartementRequest request) {
        return ResponseEntity.ok(departementService.updateDepartement(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un département")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDepartement(@PathVariable Long id) {
        departementService.deleteDepartement(id);
    }
}
