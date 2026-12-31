package tn.esprit.baw.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.baw.Entities.Equipe;
import tn.esprit.baw.Entities.EquipeDTO;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe,Long> {
    Boolean existsByNomIgnoreCase(String nom);
    List<Equipe> findBySpecialiteOrderByEntrepriseAdresse(String specialite);

    //dto
    @Query("select new tn.esprit.baw.Entities.EquipeDTO(e.nom,e.specialite)"+
    "from Equipe e join e.projets projet where projet.projetDetail.dateDebut> current date and projet.projetDetail.technologie=?1 ")
    List<EquipeDTO> findNewBySpecialite(String technologie);
}
