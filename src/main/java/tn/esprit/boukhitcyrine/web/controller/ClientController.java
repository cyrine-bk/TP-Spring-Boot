package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Client;
import tn.esprit.boukhitcyrine.service.interfaces.IClientService;

import java.util.Set;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @Operation(description = "Récupérer tous les clients")
    @GetMapping
    public Set<Client> retrieveAllClients() {
        return clientService.retrieveAllClients();
    }

    @Operation(description = "Récupérer un client par son identifiant")
    @GetMapping("/{id}")
    public Client retrieveClient(@PathVariable("id") Long id) {
        return clientService.retrieveClient(id);
    }

    @Operation(description = "Ajouter un nouveau client")
    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @Operation(description = "Modifier un client existant")
    @PutMapping
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @Operation(description = "Supprimer un client par son identifiant")
    @DeleteMapping("/{id}")
    public void removeClient(@PathVariable("id") Long id) {
        clientService.removeClient(id);
    }
}
