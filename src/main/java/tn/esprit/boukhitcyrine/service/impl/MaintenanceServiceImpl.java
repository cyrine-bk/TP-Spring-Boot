package tn.esprit.boukhitcyrine.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.boukhitcyrine.entities.Maintenance;
import tn.esprit.boukhitcyrine.repository.MaintenanceRepository;
import tn.esprit.boukhitcyrine.service.interfaces.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

@Service
@AllArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private MaintenanceRepository maintenanceRepository;

    @Override
    public Set<Maintenance> retrieveAllMaintenances() {
        return new HashSet<>(maintenanceRepository.findAll());
    }

    @Override
    public Maintenance addMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance retrieveMaintenance(Long idMaintenance) {
        return maintenanceRepository.findById(idMaintenance).get();
    }

    @Override
    public void removeMaintenance(Long idMaintenance) {
        maintenanceRepository.deleteById(idMaintenance);
    }

    // ---------------- Atelier Keywords ----------------

    @Override
    public List<Maintenance> retrieveMaintenancesFinEntre(LocalDate date1, LocalDate date2) {
        return maintenanceRepository.findByDateFinBetween(date1, date2);
    }
}
