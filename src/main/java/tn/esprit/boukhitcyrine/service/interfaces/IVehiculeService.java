package tn.esprit.boukhitcyrine.service.interfaces;

import tn.esprit.boukhitcyrine.entities.Vehicule;
import tn.esprit.boukhitcyrine.entities.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehiculeService {
    Set<Vehicule> retrieveAllVehicules();
    Vehicule addVehicule(Vehicule v);
    Vehicule updateVehicule(Vehicule v);
    Vehicule retrieveVehicule(Long idVehicule);
    void removeVehicule(Long idVehicule);

    // Affectation (ManyToOne)
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    // Affectation / desaffectation (ManyToMany)
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Atelier Keywords
    List<Vehicule> retrieveVehiculesByMarque(String marque);
    List<Vehicule> retrieveVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> retrieveVehiculesDisponibles();
    List<Vehicule> retrieveVehiculesByMarqueContenant(String chaine);
    List<Vehicule> retrieveVehiculesByModeleCommencantPar(String chaine);
    List<Vehicule> retrieveVehiculesTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> retrieveVehiculesTarifInferieurA(BigDecimal tarif);
    List<Vehicule> retrieveVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);
    List<Vehicule> retrieveVehiculesDisponiblesByMarque(String marque);
    List<Vehicule> retrieveVehiculesSuvOuBerline();
    List<Vehicule> retrieveVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
    List<Vehicule> retrieveVehiculesDisponiblesTriesParTarifAsc();
    List<Vehicule> retrieveVehiculesTriesParTarifDesc();
}
