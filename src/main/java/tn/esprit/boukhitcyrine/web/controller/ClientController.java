package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Client;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IClientService;

import java.util.Set;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @Operation(summary = "Récupérer tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients récupérée avec succès")
    @GetMapping
    public Set<Client> retrieveAllClients() {
        return clientService.retrieveAllClients();
    }

    @Operation(summary = "Récupérer un client par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client trouvé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @GetMapping("/{id}")
    public Client retrieveClient(@PathVariable("id") Long id) {
        Client client = clientService.retrieveClient(id);
        if (client == null) {
            throw new RessourceIntrouvableException("Client", id);
        }
        return client;
    }

    @Operation(summary = "Ajouter un nouveau client")
    @ApiResponse(responseCode = "201", description = "Client créé avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @Operation(summary = "Modifier un client existant")
    @ApiResponse(responseCode = "200", description = "Client mis à jour avec succès")
    @PutMapping
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @Operation(summary = "Supprimer un client par son identifiant")
    @ApiResponse(responseCode = "204", description = "Client supprimé avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeClient(@PathVariable("id") Long id) {
        clientService.removeClient(id);
    }
}
