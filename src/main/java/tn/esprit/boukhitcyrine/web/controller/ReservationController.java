package tn.esprit.boukhitcyrine.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boukhitcyrine.entities.Reservation;
import tn.esprit.boukhitcyrine.service.interfaces.IReservationService;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Tag(name = "Réservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/api/reservations")
@AllArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(description = "Récupérer toutes les réservations")
    @GetMapping
    public Set<Reservation> retrieveAllReservations() {
        return reservationService.retrieveAllReservations();
    }

    @Operation(description = "Récupérer une réservation par son identifiant")
    @GetMapping("/{id}")
    public Reservation retrieveReservation(@PathVariable("id") Long id) {
        return reservationService.retrieveReservation(id);
    }

    @Operation(description = "Ajouter une nouvelle réservation")
    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(description = "Modifier une réservation existante")
    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @Operation(description = "Supprimer une réservation par son identifiant")
    @DeleteMapping("/{id}")
    public void removeReservation(@PathVariable("id") Long id) {
        reservationService.removeReservation(id);
    }

    // ---------------- Atelier Keywords ----------------
    // la date est envoyee dans l'URL au format 2026-01-31 puis convertie avec LocalDate.parse

    @Operation(description = "14 - Réservations dont la date de début est après une date (ex : 2026-01-31)")
    @GetMapping("/debut-apres/{date}")
    public List<Reservation> getDebutApres(@PathVariable("date") String date) {
        return reservationService.retrieveReservationsDebutApres(LocalDate.parse(date));
    }

    @Operation(description = "15 - Réservations dont la date de fin est avant une date (ex : 2026-01-31)")
    @GetMapping("/fin-avant/{date}")
    public List<Reservation> getFinAvant(@PathVariable("date") String date) {
        return reservationService.retrieveReservationsFinAvant(LocalDate.parse(date));
    }
}
