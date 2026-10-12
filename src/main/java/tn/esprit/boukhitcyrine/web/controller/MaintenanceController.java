package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Maintenance;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IMaintenanceService;

import java.util.Set;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@RequestMapping("/api/maintenances")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Récupérer toutes les maintenances")
    @ApiResponse(responseCode = "200", description = "Liste des maintenances récupérée avec succès")
    @GetMapping
    public Set<Maintenance> retrieveAllMaintenances() {
        return maintenanceService.retrieveAllMaintenances();
    }

    @Operation(summary = "Récupérer une maintenance par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance trouvée"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @GetMapping("/{id}")
    public Maintenance retrieveMaintenance(@PathVariable("id") Long id) {
        Maintenance maintenance = maintenanceService.retrieveMaintenance(id);
        if (maintenance == null) {
            throw new RessourceIntrouvableException("Maintenance", id);
        }
        return maintenance;
    }

    @Operation(summary = "Ajouter une nouvelle maintenance")
    @ApiResponse(responseCode = "201", description = "Maintenance créée avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Maintenance addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.addMaintenance(maintenance);
    }

    @Operation(summary = "Modifier une maintenance existante")
    @ApiResponse(responseCode = "200", description = "Maintenance mise à jour avec succès")
    @PutMapping
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }

    @Operation(summary = "Supprimer une maintenance par son identifiant")
    @ApiResponse(responseCode = "204", description = "Maintenance supprimée avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeMaintenance(@PathVariable("id") Long id) {
        maintenanceService.removeMaintenance(id);
    }
}
