package tn.esprit.baw.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.baw.Entities.Projet;
import tn.esprit.baw.Entities.ProjetDTO;
import tn.esprit.baw.Entities.ProjetDetail;
import tn.esprit.baw.Entities.ProjetDetailDTO;
import tn.esprit.baw.Service.IProjetService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/projet")
@Tag(name="Gestion Projets")
public class ProjetRestController {
    private final IProjetService projetService;

    @PostMapping("/ajouter")
    Projet ajouterProjet(@RequestBody Projet projet){
        return projetService.create(projet);
    }

        @Operation(description = "afficer un projet selon son id")
    @GetMapping("/{id}")
    Projet getProjetById(@PathVariable("id") Long id){
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    List<Projet> getAllProjet(){
        return projetService.getAllProjet();
    }

    @PutMapping("/update/{id}")
    Projet updateProjet(@RequestBody Projet projet, @PathVariable("id") Long id){
        return projetService.updateProjet(projet,id);
    }

    @DeleteMapping("/delete/{id}")
    void deleteProjet(@PathVariable("id") Long id){
        projetService.deleteProjet(id);
    }

    @PostMapping("/addProjetAndProjetDetail")
    Projet addProjetAndProjetDetail(@RequestBody Projet projet){
        return projetService.addProjetAndProjetDetailAndAssign(projet);
    }

    @PutMapping("/assignProjetDetail/{id}/{idDetail}")
    Projet assignProjetDetailToProjet(@PathVariable Long id,@PathVariable Long idDetail){
        return projetService.assignProjetDetailToProjet(id,idDetail);
    }

    @PostMapping("/addProjetDetailAndAsignToProjet/{id}")
    Projet addProjetDetailAndAsignToProjet(@PathVariable Long id, @RequestBody ProjetDetail projetDetail){
        return projetService.addProjetDetailAndAsignToProjet(id,projetDetail);
    }
    @GetMapping("/ProjetDetail/{id}")
    ProjetDetailDTO getProjetDetailById(@PathVariable Long id){
        return projetService.getProjetDetailDTO(id);
    }

    @GetMapping("/dto/{id}")
    ProjetDTO getProjetDTO(@PathVariable Long id){
        return projetService.getProjetDTO(id);
    }

    @GetMapping("/technologie/{technologie}")
    List<Projet> getProjetByTechnologie(String technologie) {
        return projetService.getProjetByTechnologie(technologie);
    }
    @GetMapping("/cout/{cout}")
    List<Projet> findByCoutProvisoire(Long cout){
        return projetService.findByCoutProvisoire(cout);
    }
    @GetMapping("/Bydate/{d1}/{d2}")
    Long countProjetByDate(LocalDate d1, LocalDate d2){
        return projetService.countProjetByDate(d1,d2);
    }



}
