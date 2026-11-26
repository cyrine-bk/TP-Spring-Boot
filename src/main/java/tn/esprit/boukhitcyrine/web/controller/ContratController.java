package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Contrat;
import tn.esprit.boukhitcyrine.service.interfaces.IContratService;

import java.util.Set;

@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@RequestMapping("/api/contrats")
@AllArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @Operation(description = "Récupérer tous les contrats")
    @GetMapping
    public Set<Contrat> retrieveAllContrats() {
        return contratService.retrieveAllContrats();
    }

    @Operation(description = "Récupérer un contrat par son identifiant")
    @GetMapping("/{id}")
    public Contrat retrieveContrat(@PathVariable("id") Long id) {
        return contratService.retrieveContrat(id);
    }

    @Operation(description = "Ajouter un nouveau contrat")
    @PostMapping
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.addContrat(contrat);
    }

    @Operation(description = "Modifier un contrat existant")
    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }

    @Operation(description = "Supprimer un contrat par son identifiant")
    @DeleteMapping("/{id}")
    public void removeContrat(@PathVariable("id") Long id) {
        contratService.removeContrat(id);
    }
}
