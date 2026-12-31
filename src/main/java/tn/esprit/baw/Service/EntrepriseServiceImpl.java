package tn.esprit.baw.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.baw.Entities.Entreprise;
import tn.esprit.baw.Entities.Equipe;
import tn.esprit.baw.Repository.EntrepriseRepository;
import tn.esprit.baw.Repository.EquipeRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {
    private final EntrepriseRepository entrepriseRepository;
    private final EquipeRepository equipeRepository;
    @Override
    public void assignEquipeToEntreprise(Long idEntreprise,Long idEquipe) {
        Entreprise entreprise=entrepriseRepository.findById(idEntreprise).get();
        Equipe equipe=equipeRepository.findById(idEquipe).get();

        entreprise.getEquipes().add(equipe);
        entrepriseRepository.save(entreprise);
    }

    @Override
    public Entreprise addEntrepriseAndAssigeEquipe(Entreprise entreprise){
        entrepriseRepository.save(entreprise);
        entreprise.getEquipes().forEach(equipe -> {
            equipe.setEntreprise(entreprise);
            equipeRepository.save(equipe);
        });
        return entreprise;
    }
    @Override
    public Entreprise afficherEntrepriseByNom(String nomEntreprise) {
        return entrepriseRepository.findByNom(nomEntreprise);
    }

    @Override
    public List<Entreprise> getListOfEntrepriseByName(String nom){
        return entrepriseRepository.readByNomContainingOrderByAdresseAsc(nom);
    }

}
