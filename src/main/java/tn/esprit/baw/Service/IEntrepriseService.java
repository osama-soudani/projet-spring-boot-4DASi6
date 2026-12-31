package tn.esprit.baw.Service;

import tn.esprit.baw.Entities.Entreprise;

import java.util.List;

public interface IEntrepriseService {
    void assignEquipeToEntreprise(Long idEntreprise,Long idEquipe);
    Entreprise addEntrepriseAndAssigeEquipe(Entreprise entreprise);
    Entreprise afficherEntrepriseByNom(String nomEntreprise);
    List<Entreprise> getListOfEntrepriseByName(String nom);
}
