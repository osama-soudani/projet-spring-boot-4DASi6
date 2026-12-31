package tn.esprit.baw.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.baw.Entities.Equipe;
import tn.esprit.baw.Repository.EquipeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipeServiceImpl implements IEquipeService {
    private final EquipeRepository equipeRepository;
    @Override
    public boolean checkEquipeByname(String nom) {
        return equipeRepository.existsByNomIgnoreCase(nom);
    }
    @Override
    public List<Equipe> findBySpecialite(String specialite){
        return equipeRepository.findBySpecialiteOrderByEntrepriseAdresse(specialite);
    }
}
