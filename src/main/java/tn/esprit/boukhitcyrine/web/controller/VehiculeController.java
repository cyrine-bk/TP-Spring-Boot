package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Vehicule;
import tn.esprit.boukhitcyrine.service.interfaces.IVehiculeService;

import tn.esprit.boukhitcyrine.entities.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Tag(name = "Véhicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/api/vehicules")
@AllArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(description = "Récupérer tous les véhicules")
    @GetMapping
    public Set<Vehicule> retrieveAllVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @Operation(description = "Récupérer un véhicule par son identifiant")
    @GetMapping("/{id}")
    public Vehicule retrieveVehicule(@PathVariable("id") Long id) {
        return vehiculeService.retrieveVehicule(id);
    }

    @Operation(description = "Ajouter un nouveau véhicule")
    @PostMapping
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @Operation(description = "Modifier un véhicule existant")
    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(description = "Supprimer un véhicule par son identifiant")
    @DeleteMapping("/{id}")
    public void removeVehicule(@PathVariable("id") Long id) {
        vehiculeService.removeVehicule(id);
    }

    // ---------------- Affectation / Desaffectation ----------------

    @Operation(description = "Affecter un véhicule à une agence")
    @PutMapping("/affecter-vehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable("idVehicule") Long idVehicule,
                                     @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @Operation(description = "Installer un équipement sur un véhicule")
    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                       @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(description = "Retirer un équipement d'un véhicule")
    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ---------------- Atelier Keywords ----------------

    // Partie I
    @Operation(description = "1 - Véhicules d'une marque précise")
    @GetMapping("/marque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable("marque") String marque) {
        return vehiculeService.retrieveVehiculesByMarque(marque);
    }

    @Operation(description = "2 - Véhicules d'une catégorie donnée")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getByCategorie(@PathVariable("categorie") CategorieVehicule categorie) {
        return vehiculeService.retrieveVehiculesByCategorie(categorie);
    }

    @Operation(description = "3 - Véhicules disponibles")
    @GetMapping("/disponibles")
    public List<Vehicule> getDisponibles() {
        return vehiculeService.retrieveVehiculesDisponibles();
    }

    // Partie II
    @Operation(description = "5 - Véhicules dont la marque contient une chaîne")
    @GetMapping("/marque-contient/{chaine}")
    public List<Vehicule> getByMarqueContenant(@PathVariable("chaine") String chaine) {
        return vehiculeService.retrieveVehiculesByMarqueContenant(chaine);
    }

    @Operation(description = "6 - Véhicules dont le modèle commence par une chaîne")
    @GetMapping("/modele-commence-par/{chaine}")
    public List<Vehicule> getByModeleCommencantPar(@PathVariable("chaine") String chaine) {
        return vehiculeService.retrieveVehiculesByModeleCommencantPar(chaine);
    }

    // Partie III
    @Operation(description = "8 - Véhicules dont le tarif est supérieur à une valeur (ex : 100)")
    @GetMapping("/tarif-superieur/{tarif}")
    public List<Vehicule> getTarifSuperieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesTarifSuperieurA(tarif);
    }

    @Operation(description = "9 - Véhicules dont le tarif est inférieur à une valeur (ex : 50)")
    @GetMapping("/tarif-inferieur/{tarif}")
    public List<Vehicule> getTarifInferieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesTarifInferieurA(tarif);
    }

    @Operation(description = "10 - Véhicules dont le tarif est supérieur ou égal à une valeur (ex : 80)")
    @GetMapping("/tarif-superieur-egal/{tarif}")
    public List<Vehicule> getTarifSuperieurOuEgal(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesTarifSuperieurOuEgalA(tarif);
    }

    // Partie IV
    @Operation(description = "11 - Véhicules disponibles d'une marque donnée")
    @GetMapping("/disponibles/marque/{marque}")
    public List<Vehicule> getDisponiblesByMarque(@PathVariable("marque") String marque) {
        return vehiculeService.retrieveVehiculesDisponiblesByMarque(marque);
    }

    @Operation(description = "12 - Véhicules de catégorie SUV ou BERLINE")
    @GetMapping("/suv-ou-berline")
    public List<Vehicule> getSuvOuBerline() {
        return vehiculeService.retrieveVehiculesSuvOuBerline();
    }

    @Operation(description = "13 - Véhicules d'une marque donnée avec un tarif inférieur à une valeur (ex : 100)")
    @GetMapping("/marque/{marque}/tarif-inferieur/{tarif}")
    public List<Vehicule> getByMarqueEtTarifInferieur(@PathVariable("marque") String marque,
                                                      @PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.retrieveVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    // Partie VI
    @Operation(description = "17 - Véhicules disponibles triés par tarif croissant")
    @GetMapping("/disponibles/tri-tarif-asc")
    public List<Vehicule> getDisponiblesTriesAsc() {
        return vehiculeService.retrieveVehiculesDisponiblesTriesParTarifAsc();
    }

    @Operation(description = "18 - Véhicules triés par tarif décroissant")
    @GetMapping("/tri-tarif-desc")
    public List<Vehicule> getTriesDesc() {
        return vehiculeService.retrieveVehiculesTriesParTarifDesc();
    }
}
