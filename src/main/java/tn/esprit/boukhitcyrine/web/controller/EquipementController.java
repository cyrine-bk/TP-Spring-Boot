package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Equipement;
import tn.esprit.boukhitcyrine.service.interfaces.IEquipementService;

import java.util.Set;

@Tag(name = "Équipements", description = "Gestion des équipements")
@RestController
@RequestMapping("/api/equipements")
@AllArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(description = "Récupérer tous les équipements")
    @GetMapping
    public Set<Equipement> retrieveAllEquipements() {
        return equipementService.retrieveAllEquipements();
    }

    @Operation(description = "Récupérer un équipement par son identifiant")
    @GetMapping("/{id}")
    public Equipement retrieveEquipement(@PathVariable("id") Long id) {
        return equipementService.retrieveEquipement(id);
    }

    @Operation(description = "Ajouter un nouvel équipement")
    @PostMapping
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    @Operation(description = "Modifier un équipement existant")
    @PutMapping
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }

    @Operation(description = "Supprimer un équipement par son identifiant")
    @DeleteMapping("/{id}")
    public void removeEquipement(@PathVariable("id") Long id) {
        equipementService.removeEquipement(id);
    }
}
