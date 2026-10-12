package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Agence;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IAgenceService;

import java.util.Set;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("/api/agences")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(summary = "Récupérer toutes les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences récupérée avec succès")
    @GetMapping
    public Set<Agence> retrieveAllAgences() {
        return agenceService.retrieveAllAgences();
    }

    @Operation(summary = "Récupérer une agence par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{id}")
    public Agence retrieveAgence(@PathVariable("id") Long id) {
        Agence agence = agenceService.retrieveAgence(id);
        if (agence == null) {
            throw new RessourceIntrouvableException("Agence", id);
        }
        return agence;
    }

    @Operation(summary = "Ajouter une nouvelle agence")
    @ApiResponse(responseCode = "201", description = "Agence créée avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @Operation(summary = "Modifier une agence existante")
    @ApiResponse(responseCode = "200", description = "Agence mise à jour avec succès")
    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @Operation(summary = "Supprimer une agence par son identifiant")
    @ApiResponse(responseCode = "204", description = "Agence supprimée avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeAgence(@PathVariable("id") Long id) {
        agenceService.removeAgence(id);
    }
}
