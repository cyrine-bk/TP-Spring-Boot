package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Paiement;
import tn.esprit.boukhitcyrine.service.interfaces.IPaiementService;

import java.util.Set;

@Tag(name = "Paiements", description = "Gestion des paiements")
@RestController
@RequestMapping("/api/paiements")
@AllArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;

    @Operation(description = "Récupérer tous les paiements")
    @GetMapping
    public Set<Paiement> retrieveAllPaiements() {
        return paiementService.retrieveAllPaiements();
    }

    @Operation(description = "Récupérer un paiement par son identifiant")
    @GetMapping("/{id}")
    public Paiement retrievePaiement(@PathVariable("id") Long id) {
        return paiementService.retrievePaiement(id);
    }

    @Operation(description = "Ajouter un nouveau paiement")
    @PostMapping
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return paiementService.addPaiement(paiement);
    }

    @Operation(description = "Modifier un paiement existant")
    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }

    @Operation(description = "Supprimer un paiement par son identifiant")
    @DeleteMapping("/{id}")
    public void removePaiement(@PathVariable("id") Long id) {
        paiementService.removePaiement(id);
    }
}
