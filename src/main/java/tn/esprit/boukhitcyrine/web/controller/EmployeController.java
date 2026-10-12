package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Employe;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IEmployeService;

import java.util.Set;

@Tag(name = "Employés", description = "Gestion des employés")
@RestController
@RequestMapping("/api/employes")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(summary = "Récupérer tous les employés")
    @ApiResponse(responseCode = "200", description = "Liste des employés récupérée avec succès")
    @GetMapping
    public Set<Employe> retrieveAllEmployes() {
        return employeService.retrieveAllEmployes();
    }

    @Operation(summary = "Récupérer un employé par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @GetMapping("/{id}")
    public Employe retrieveEmploye(@PathVariable("id") Long id) {
        Employe employe = employeService.retrieveEmploye(id);
        if (employe == null) {
            throw new RessourceIntrouvableException("Employe", id);
        }
        return employe;
    }

    @Operation(summary = "Ajouter un nouvel employé")
    @ApiResponse(responseCode = "201", description = "Employé créé avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @Operation(summary = "Modifier un employé existant")
    @ApiResponse(responseCode = "200", description = "Employé mis à jour avec succès")
    @PutMapping
    public Employe updateEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @Operation(summary = "Supprimer un employé par son identifiant")
    @ApiResponse(responseCode = "204", description = "Employé supprimé avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeEmploye(@PathVariable("id") Long id) {
        employeService.removeEmploye(id);
    }
}
