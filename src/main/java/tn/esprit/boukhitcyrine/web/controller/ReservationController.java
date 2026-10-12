package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Reservation;
import tn.esprit.boukhitcyrine.exception.RessourceIntrouvableException;
import tn.esprit.boukhitcyrine.service.interfaces.IReservationService;

import java.util.Set;

@Tag(name = "Réservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Récupérer toutes les réservations")
    @ApiResponse(responseCode = "200", description = "Liste des réservations récupérée avec succès")
    @GetMapping
    public Set<Reservation> retrieveAllReservations() {
        return reservationService.retrieveAllReservations();
    }

    @Operation(summary = "Récupérer une réservation par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @GetMapping("/{id}")
    public Reservation retrieveReservation(@PathVariable("id") Long id) {
        Reservation reservation = reservationService.retrieveReservation(id);
        if (reservation == null) {
            throw new RessourceIntrouvableException("Reservation", id);
        }
        return reservation;
    }

    @Operation(summary = "Ajouter une nouvelle réservation")
    @ApiResponse(responseCode = "201", description = "Réservation créée avec succès")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(summary = "Modifier une réservation existante")
    @ApiResponse(responseCode = "200", description = "Réservation mise à jour avec succès")
    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @Operation(summary = "Supprimer une réservation par son identifiant")
    @ApiResponse(responseCode = "204", description = "Réservation supprimée avec succès")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeReservation(@PathVariable("id") Long id) {
        reservationService.removeReservation(id);
    }
}
