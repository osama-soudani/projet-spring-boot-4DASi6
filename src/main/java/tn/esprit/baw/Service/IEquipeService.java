package tn.esprit.baw.Service;

import tn.esprit.baw.Entities.Equipe;

import java.util.List;

public interface IEquipeService {
    boolean checkEquipeByname(String nom);
    List<Equipe> findBySpecialite(String specialite);
}
