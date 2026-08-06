package com.paka.medicare.controller;

import com.paka.medicare.domain.enumeration.Role;
import com.paka.medicare.dto.request.UtilisateurRequest;
import com.paka.medicare.dto.response.UtilisateurResponse;
import com.paka.medicare.service.UtilisateurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/utilisateurs")
@RequiredArgsConstructor
@Tag(name = "02. Utilisateurs & Annuaire", description = "Gestion des comptes des 10 rôles (Rôles suggérés : ADMIN_IT, DIRECTEUR_MEDICAL)")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PostMapping
    @Operation(summary = "Créer un compte utilisateur (médical, administratif ou patient)")
    public ResponseEntity<UtilisateurResponse> createUtilisateur(@Valid @RequestBody UtilisateurRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurService.createUtilisateur(request));
    }

    @GetMapping
    @Operation(summary = "Lister tous les utilisateurs")
    public ResponseEntity<List<UtilisateurResponse>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.getAllUtilisateurs());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un utilisateur par son identifiant")
    public ResponseEntity<UtilisateurResponse> getUtilisateurById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getUtilisateurById(id));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Rechercher un utilisateur par son adresse email")
    public ResponseEntity<UtilisateurResponse> getUtilisateurByEmail(@PathVariable String email) {
        return ResponseEntity.ok(utilisateurService.getUtilisateurByEmail(email));
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Filtrer les utilisateurs par rôle")
    public ResponseEntity<List<UtilisateurResponse>> getUtilisateursByRole(@PathVariable Role role) {
        return ResponseEntity.ok(utilisateurService.getUtilisateursByRole(role));
    }

    @GetMapping("/departement/{departementId}")
    @Operation(summary = "Lister le personnel affecté à un département")
    public ResponseEntity<List<UtilisateurResponse>> getUtilisateursByDepartement(@PathVariable Long departementId) {
        return ResponseEntity.ok(utilisateurService.getUtilisateursByDepartement(departementId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un compte utilisateur")
    public ResponseEntity<UtilisateurResponse> updateUtilisateur(@PathVariable Long id, @Valid @RequestBody UtilisateurRequest request) {
        return ResponseEntity.ok(utilisateurService.updateUtilisateur(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUtilisateur(@PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
    }
}
