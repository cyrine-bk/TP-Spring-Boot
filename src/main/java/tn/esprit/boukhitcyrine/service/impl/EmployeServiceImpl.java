package tn.esprit.boukhitcyrine.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.boukhitcyrine.entities.Agence;
import tn.esprit.boukhitcyrine.entities.Employe;
import tn.esprit.boukhitcyrine.repository.AgenceRepository;
import tn.esprit.boukhitcyrine.repository.EmployeRepository;
import tn.esprit.boukhitcyrine.service.interfaces.IEmployeService;

import java.util.Set;
import java.util.HashSet;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private EmployeRepository employeRepository;
    private AgenceRepository agenceRepository;

    @Override
    public Set<Employe> retrieveAllEmployes() {
        return new HashSet<>(employeRepository.findAll());
    }

    @Override
    public Employe addEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe updateEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe retrieveEmploye(Long idEmploye) {
        return employeRepository.findById(idEmploye).get();
    }

    @Override
    public void removeEmploye(Long idEmploye) {
        employeRepository.deleteById(idEmploye);
    }

    // ---------------- Affectation / Desaffectation ----------------
    // Relation Employe (*) ---- (1) Agence : ManyToOne bidirectionnelle
    // Employe est le cote proprietaire (Agence a le mappedBy) donc on travaille sur l'employe

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).get();
        // on casse le lien : agence_id passe a null, l'employe n'est pas supprime
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).get();
        Agence agence = agenceRepository.findById(idAgence).get();

        // un employe ne peut avoir qu'une seule agence :
        // s'il est deja affecte a une autre agence, on le desaffecte d'abord (transfert)
        if (employe.getAgence() != null) {
            desaffecterEmploye(idEmploye);
        }

        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
