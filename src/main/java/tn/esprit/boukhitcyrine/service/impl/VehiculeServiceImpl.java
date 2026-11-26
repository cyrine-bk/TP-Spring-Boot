package tn.esprit.boukhitcyrine.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.boukhitcyrine.entities.Agence;
import tn.esprit.boukhitcyrine.entities.CategorieVehicule;
import tn.esprit.boukhitcyrine.entities.Equipement;
import tn.esprit.boukhitcyrine.entities.StatutVehicule;
import tn.esprit.boukhitcyrine.entities.Vehicule;
import tn.esprit.boukhitcyrine.repository.AgenceRepository;
import tn.esprit.boukhitcyrine.repository.EquipementRepository;
import tn.esprit.boukhitcyrine.repository.VehiculeRepository;
import tn.esprit.boukhitcyrine.service.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private VehiculeRepository vehiculeRepository;
    private AgenceRepository agenceRepository;
    private EquipementRepository equipementRepository;

    @Override
    public Set<Vehicule> retrieveAllVehicules() {
        return new HashSet<>(vehiculeRepository.findAll());
    }

    @Override
    public Vehicule addVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule retrieveVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).get();
    }

    @Override
    public void removeVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    // ---------------- Affectation ManyToOne ----------------
    // Vehicule (*) ---- (1) Agence : le vehicule est le cote proprietaire

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Agence agence = agenceRepository.findById(idAgence).get();

        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    // ---------------- Affectation / Desaffectation ManyToMany ----------------
    // Vehicule (*) ---- (*) Equipement : Equipement a le mappedBy,
    // donc Vehicule est le parent -> on ajoute / retire dans vehicule.getEquipements()

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        // on ajoute l'equipement dans la liste du vehicule (cote parent)
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        // on retire seulement le lien (ligne de la table d'association), l'equipement reste en base
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    // ---------------- Atelier Keywords ----------------

    @Override
    public List<Vehicule> retrieveVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> retrieveVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> retrieveVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retrieveVehiculesByMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> retrieveVehiculesByModeleCommencantPar(String chaine) {
        return vehiculeRepository.findByModeleStartingWith(chaine);
    }

    @Override
    public List<Vehicule> retrieveVehiculesTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> retrieveVehiculesTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> retrieveVehiculesTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> retrieveVehiculesDisponiblesByMarque(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retrieveVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> retrieveVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> retrieveVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retrieveVehiculesTriesParTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}
