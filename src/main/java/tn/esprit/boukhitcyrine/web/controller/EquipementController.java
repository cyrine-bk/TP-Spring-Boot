package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Equipement;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IEquipementService;

import java.util.Set;

@Tag(name = "Équipements", description = "Gestion des équipements")
@RestController
@RequestMapping("/api/equipements")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(summary = "Récupérer tous les équipements")
    @ApiResponse(responseCode = "200", description = "Liste des équipements récupérée avec succès")
    @GetMapping
    public Set<Equipement> retrieveAllEquipements() {
        return equipementService.retrieveAllEquipements();
    }

    @Operation(summary = "Récupérer un équipement par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @GetMapping("/{id}")
    public Equipement retrieveEquipement(@PathVariable("id") Long id) {
        Equipement equipement = equipementService.retrieveEquipement(id);
        if (equipement == null) {
            throw new RessourceIntrouvableException("Equipement", id);
        }
        return equipement;
    }

    @Operation(summary = "Ajouter un nouvel équipement")
    @ApiResponse(responseCode = "201", description = "Équipement créé avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    @Operation(summary = "Modifier un équipement existant")
    @ApiResponse(responseCode = "200", description = "Équipement mis à jour avec succès")
    @PutMapping
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }

    @Operation(summary = "Supprimer un équipement par son identifiant")
    @ApiResponse(responseCode = "204", description = "Équipement supprimé avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeEquipement(@PathVariable("id") Long id) {
        equipementService.removeEquipement(id);
    }
}
