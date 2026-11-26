package tn.esprit.boukhitcyrine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.boukhitcyrine.entities.CategorieVehicule;
import tn.esprit.boukhitcyrine.entities.StatutVehicule;
import tn.esprit.boukhitcyrine.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Partie I : recherches simples =====

    // 1 - vehicules d'une marque precise
    List<Vehicule> findByMarque(String marque);

    // 2 - vehicules d'une categorie donnee
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3 - vehicules selon le statut (on passera DISPONIBLE dans le service)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ===== Partie II : recherches partielles =====

    // 5 - la marque contient la chaine saisie  -> LIKE '%chaine%'
    List<Vehicule> findByMarqueContaining(String chaine);

    // 6 - le modele commence par la chaine saisie  -> LIKE 'chaine%'
    List<Vehicule> findByModeleStartingWith(String chaine);

    // ===== Partie III : comparaisons numeriques =====

    // 8 - tarif > valeur (100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9 - tarif < valeur (50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10 - tarif >= valeur (80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV : combinaison de criteres =====

    // 11 - marque donnee ET statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12 - categorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13 - marque donnee ET tarif < 100 DT
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI : tri =====

    // 17 - vehicules disponibles tries par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18 - tous les vehicules tries par tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
