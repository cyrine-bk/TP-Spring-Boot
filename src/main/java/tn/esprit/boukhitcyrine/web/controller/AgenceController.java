package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Agence;
import tn.esprit.boukhitcyrine.service.interfaces.IAgenceService;

import java.util.List;
import java.util.Set;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("/api/agences")
@AllArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(description = "Récupérer toutes les agences")
    @GetMapping
    public Set<Agence> retrieveAllAgences() {
        return agenceService.retrieveAllAgences();
    }

    @Operation(description = "Récupérer une agence par son identifiant")
    @GetMapping("/{id}")
    public Agence retrieveAgence(@PathVariable("id") Long id) {
        return agenceService.retrieveAgence(id);
    }

    @Operation(description = "Ajouter une nouvelle agence")
    @PostMapping
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @Operation(description = "Modifier une agence existante")
    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    @Operation(description = "Supprimer une agence par son identifiant")
    @DeleteMapping("/{id}")
    public void removeAgence(@PathVariable("id") Long id) {
        agenceService.removeAgence(id);
    }

    // ---------------- Atelier Keywords ----------------

    @Operation(description = "4 - Agences situées dans une ville donnée")
    @GetMapping("/ville/{ville}")
    public List<Agence> getByVille(@PathVariable("ville") String ville) {
        return agenceService.retrieveAgencesByVille(ville);
    }

    @Operation(description = "7 - Agences dont le nom se termine par une chaîne")
    @GetMapping("/nom-termine-par/{chaine}")
    public List<Agence> getByNomSeTerminantPar(@PathVariable("chaine") String chaine) {
        return agenceService.retrieveAgencesByNomSeTerminantPar(chaine);
    }
}
