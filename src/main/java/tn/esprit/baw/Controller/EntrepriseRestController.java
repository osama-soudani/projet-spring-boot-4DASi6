package tn.esprit.baw.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprit.baw.Entities.Entreprise;
import tn.esprit.baw.Repository.EntrepriseRepository;
import tn.esprit.baw.Service.EntrepriseServiceImpl;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/entreprise")
public class EntrepriseRestController {
private final EntrepriseServiceImpl entrepriseService;

@PostMapping("/assignEquipeToEntreprise/{idEntreprise}/{idEquipe}")
    void assignEquipeToEntreprise(@PathVariable Long  idEntreprise,@PathVariable Long idEquipe){
     entrepriseService.assignEquipeToEntreprise(idEntreprise,idEquipe);
}

@PostMapping("addEntrepriseAndAssigeEquipe")
    Entreprise addEntrepriseAndAssigeEquipe(@RequestBody Entreprise entreprise){
    return entrepriseService.addEntrepriseAndAssigeEquipe(entreprise);
}
@GetMapping("/nom/{nom}")
    Entreprise getEntrepriseByNom(@PathVariable String nom){
    return entrepriseService.afficherEntrepriseByNom(nom);
}

@GetMapping("/nom/{nom}/sorted")
List<Entreprise> getSortedEntrepriseByNom(@PathVariable String nom){
    return  entrepriseService.getListOfEntrepriseByName(nom);
}

}
