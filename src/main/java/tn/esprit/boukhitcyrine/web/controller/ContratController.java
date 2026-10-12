package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Contrat;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IContratService;

import java.util.Set;

@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@RequestMapping("/api/contrats")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @Operation(summary = "Récupérer tous les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats récupérée avec succès")
    @GetMapping
    public Set<Contrat> retrieveAllContrats() {
        return contratService.retrieveAllContrats();
    }

    @Operation(summary = "Récupérer un contrat par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public Contrat retrieveContrat(@PathVariable("id") Long id) {
        Contrat contrat = contratService.retrieveContrat(id);
        if (contrat == null) {
            throw new RessourceIntrouvableException("Contrat", id);
        }
        return contrat;
    }

    @Operation(summary = "Ajouter un nouveau contrat")
    @ApiResponse(responseCode = "201", description = "Contrat créé avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.addContrat(contrat);
    }

    @Operation(summary = "Modifier un contrat existant")
    @ApiResponse(responseCode = "200", description = "Contrat mis à jour avec succès")
    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }

    @Operation(summary = "Supprimer un contrat par son identifiant")
    @ApiResponse(responseCode = "204", description = "Contrat supprimé avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeContrat(@PathVariable("id") Long id) {
        contratService.removeContrat(id);
    }
}
