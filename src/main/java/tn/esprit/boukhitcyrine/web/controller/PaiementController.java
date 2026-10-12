package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Paiement;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IPaiementService;

import java.util.Set;

@Tag(name = "Paiements", description = "Gestion des paiements")
@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;

    @Operation(summary = "Récupérer tous les paiements")
    @ApiResponse(responseCode = "200", description = "Liste des paiements récupérée avec succès")
    @GetMapping
    public Set<Paiement> retrieveAllPaiements() {
        return paiementService.retrieveAllPaiements();
    }

    @Operation(summary = "Récupérer un paiement par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement trouvé"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    })
    @GetMapping("/{id}")
    public Paiement retrievePaiement(@PathVariable("id") Long id) {
        Paiement paiement = paiementService.retrievePaiement(id);
        if (paiement == null) {
            throw new RessourceIntrouvableException("Paiement", id);
        }
        return paiement;
    }

    @Operation(summary = "Ajouter un nouveau paiement")
    @ApiResponse(responseCode = "201", description = "Paiement créé avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return paiementService.addPaiement(paiement);
    }

    @Operation(summary = "Modifier un paiement existant")
    @ApiResponse(responseCode = "200", description = "Paiement mis à jour avec succès")
    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }

    @Operation(summary = "Supprimer un paiement par son identifiant")
    @ApiResponse(responseCode = "204", description = "Paiement supprimé avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removePaiement(@PathVariable("id") Long id) {
        paiementService.removePaiement(id);
    }
}
