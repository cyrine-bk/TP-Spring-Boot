package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Maintenance;
import tn.esprit.boukhitcyrine.service.interfaces.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@RequestMapping("/api/maintenances")
@AllArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(description = "Récupérer toutes les maintenances")
    @GetMapping
    public Set<Maintenance> retrieveAllMaintenances() {
        return maintenanceService.retrieveAllMaintenances();
    }

    @Operation(description = "Récupérer une maintenance par son identifiant")
    @GetMapping("/{id}")
    public Maintenance retrieveMaintenance(@PathVariable("id") Long id) {
        return maintenanceService.retrieveMaintenance(id);
    }

    @Operation(description = "Ajouter une nouvelle maintenance")
    @PostMapping
    public Maintenance addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.addMaintenance(maintenance);
    }

    @Operation(description = "Modifier une maintenance existante")
    @PutMapping
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }

    @Operation(description = "Supprimer une maintenance par son identifiant")
    @DeleteMapping("/{id}")
    public void removeMaintenance(@PathVariable("id") Long id) {
        maintenanceService.removeMaintenance(id);
    }

    // ---------------- Atelier Keywords ----------------

    @Operation(description = "16 - Maintenances dont la date de fin est entre deux dates (ex : 2026-01-01 et 2026-12-31)")
    @GetMapping("/fin-entre/{date1}/{date2}")
    public List<Maintenance> getFinEntre(@PathVariable("date1") String date1,
                                         @PathVariable("date2") String date2) {
        return maintenanceService.retrieveMaintenancesFinEntre(LocalDate.parse(date1), LocalDate.parse(date2));
    }
}
