package tn.esprit.boukhitcyrine.service.interfaces;

import tn.esprit.boukhitcyrine.entities.Reservation;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IReservationService {
    Set<Reservation> retrieveAllReservations();
    Reservation addReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    Reservation retrieveReservation(Long idReservation);
    void removeReservation(Long idReservation);

    // Atelier Keywords
    List<Reservation> retrieveReservationsDebutApres(LocalDate date);
    List<Reservation> retrieveReservationsFinAvant(LocalDate date);
}
