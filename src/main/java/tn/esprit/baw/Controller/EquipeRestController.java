package tn.esprit.baw.Controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.baw.Entities.Equipe;
import tn.esprit.baw.Service.IEquipeService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/equipe")
public class EquipeRestController {
    private final IEquipeService equipeService;

    @GetMapping("/specialite/{specialite}")
     List<Equipe> findByspecialite(String specialite){
        return equipeService.findBySpecialite(specialite);
    }
    @GetMapping("/check/{nom}")
    boolean checkEquipeByname(String nom) {
        return equipeService.checkEquipeByname(nom);
    }
}
