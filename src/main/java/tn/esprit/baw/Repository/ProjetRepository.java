package tn.esprit.baw.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.baw.Entities.Projet;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProjetRepository extends JpaRepository<Projet,Long> {
 List<Projet> findByProjetDetail_Technologie(String technologie);
 List<Projet> findByProjetDetail_CoutProvisoireGreaterThan(Long cout);
 Long countByProjetDetail_DateDebutBetween(LocalDate dateDebut, LocalDate dateDebut2);
}
