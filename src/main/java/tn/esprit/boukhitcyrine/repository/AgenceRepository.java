package tn.esprit.boukhitcyrine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.boukhitcyrine.entities.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4 - agences situees dans une ville donnee
    List<Agence> findByVille(String ville);

    // 7 - agences dont le nom se termine par la chaine saisie  -> LIKE '%chaine'
    List<Agence> findByNomEndingWith(String chaine);
}
