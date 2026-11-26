package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Employe;
import tn.esprit.boukhitcyrine.service.interfaces.IEmployeService;

import java.util.Set;

@Tag(name = "Employés", description = "Gestion des employés")
@RestController
@RequestMapping("/api/employes")
@AllArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(description = "Récupérer tous les employés")
    @GetMapping
    public Set<Employe> retrieveAllEmployes() {
        return employeService.retrieveAllEmployes();
    }

    @Operation(description = "Récupérer un employé par son identifiant")
    @GetMapping("/{id}")
    public Employe retrieveEmploye(@PathVariable("id") Long id) {
        return employeService.retrieveEmploye(id);
    }

    @Operation(description = "Ajouter un nouvel employé")
    @PostMapping
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @Operation(description = "Modifier un employé existant")
    @PutMapping
    public Employe updateEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @Operation(description = "Supprimer un employé par son identifiant")
    @DeleteMapping("/{id}")
    public void removeEmploye(@PathVariable("id") Long id) {
        employeService.removeEmploye(id);
    }

    // ---------------- Affectation / Desaffectation ----------------

    @Operation(description = "Désaffecter un employé de son agence")
    @PutMapping("/desaffecter-employe/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable("idEmploye") Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @Operation(description = "Affecter (muter) un employé vers une agence")
    @PutMapping("/affecter-employe/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(@PathVariable("idEmploye") Long idEmploye,
                                   @PathVariable("idAgence") Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}
