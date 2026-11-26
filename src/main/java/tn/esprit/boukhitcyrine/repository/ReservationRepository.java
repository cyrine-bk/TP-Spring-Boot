package tn.esprit.boukhitcyrine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.boukhitcyrine.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // 14 - reservations dont la date de debut est apres une date donnee
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15 - reservations dont la date de fin est avant une date donnee
    List<Reservation> findByDateFinBefore(LocalDate date);
}
