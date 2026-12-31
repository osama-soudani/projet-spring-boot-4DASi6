package tn.esprit.baw.Service;

import tn.esprit.baw.Entities.Projet;
import tn.esprit.baw.Entities.ProjetDTO;
import tn.esprit.baw.Entities.ProjetDetail;
import tn.esprit.baw.Entities.ProjetDetailDTO;

import java.time.LocalDate;
import java.util.List;

public interface IProjetService {
    Projet create(Projet projet);
    List<Projet> getAllProjet();
    Projet getProjetById(Long id);
    Projet updateProjet(Projet projet,Long id);
    void deleteProjet(Long id);
    Projet addProjetAndProjetDetailAndAssign(Projet projet);
    Projet assignProjetDetailToProjet(Long id,Long idDetail);
    Projet addProjetDetailAndAsignToProjet(Long id,ProjetDetail projetDetail);
    ProjetDetailDTO getProjetDetailDTO(Long id);
    ProjetDTO getProjetDTO(Long idProjet);
    List<Projet> getProjetByTechnologie(String technologie);
    List<Projet> findByCoutProvisoire(Long cout);
    Long countProjetByDate(LocalDate d1,LocalDate d2);


}
