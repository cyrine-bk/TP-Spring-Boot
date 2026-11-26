package tn.esprit.boukhitcyrine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.boukhitcyrine.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // 16 - maintenances dont la date de fin est entre deux dates
    List<Maintenance> findByDateFinBetween(LocalDate date1, LocalDate date2);
}
