package tn.esprit.boukhitcyrine.service.interfaces;

import tn.esprit.boukhitcyrine.entities.Maintenance;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IMaintenanceService {
    Set<Maintenance> retrieveAllMaintenances();
    Maintenance addMaintenance(Maintenance m);
    Maintenance updateMaintenance(Maintenance m);
    Maintenance retrieveMaintenance(Long idMaintenance);
    void removeMaintenance(Long idMaintenance);

    // Atelier Keywords
    List<Maintenance> retrieveMaintenancesFinEntre(LocalDate date1, LocalDate date2);
}
