package tn.esprit.baw.Service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.baw.Entities.Projet;
import tn.esprit.baw.Entities.ProjetDTO;
import tn.esprit.baw.Entities.ProjetDetail;
import tn.esprit.baw.Entities.ProjetDetailDTO;
import tn.esprit.baw.Repository.ProjetDetailRepository;
import tn.esprit.baw.Repository.ProjetRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService{

    private final ProjetRepository projetRepository;
    private final ProjetDetailRepository projetDetailRepository;
    @Autowired
    private ProjetMapper projetMapper;

    @Override
    public Projet create(Projet projet) {
    return projetRepository.save(projet);
    }

    @Override
    public List<Projet> getAllProjet() {
        return projetRepository.findAll();
    }

    @Override
    public Projet getProjetById(Long id) {

        return projetRepository.findById(id)
                .orElseThrow(()->  new IllegalArgumentException("projet doesnt exist"));
    }

    @Override
    public Projet updateProjet(Projet projet,Long id) {
        projet.setId(id);

        return projetRepository.save(projet);
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);

    }
    @Override
    public Projet addProjetAndProjetDetailAndAssign(Projet projet) {
        return projetRepository.save(projet);
    }
    @Override
    public Projet assignProjetDetailToProjet(Long id, Long idDetail) {
        Projet projet = getProjetById(id);
        ProjetDetail projetDetail=projetDetailRepository.findById(idDetail).get();
        return projet;
    }
    @Override
    public Projet addProjetDetailAndAsignToProjet(Long id, ProjetDetail projetDetail) {
        Projet projet = getProjetById(id);
        projet.setProjetDetail(projetDetail);
        return projetRepository.save(projet);
    }

    @Override
    public ProjetDetailDTO getProjetDetailDTO(Long id){
        ProjetDetail projetDetail = projetDetailRepository.findById(id).get();
        return convertTOTDO(projetDetail);
    }

     ProjetDetailDTO convertTOTDO(ProjetDetail projetDetail){
        ProjetDetailDTO projetDetailDTO = new ProjetDetailDTO();
        projetDetailDTO.setDescription(projetDetail.getDescription());
        projetDetailDTO.setTechnologie(projetDetail.getTechnologie());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        projetDetailDTO.setDateDebut(projetDetail.getDateDebut().format(formatter));
        return projetDetailDTO;
     }
     @Override
    public ProjetDTO getProjetDTO(Long id){
        Projet projet = projetRepository.findById(id).get();
        return  projetMapper.convertToProjetDTO(projet);

     }

     @Override
    public List<Projet> getProjetByTechnologie(String technologie) {
        return projetRepository.findByProjetDetail_Technologie(technologie);
     }
     @Override
    public List<Projet> findByCoutProvisoire(Long cout){
        return projetRepository.findByProjetDetail_CoutProvisoireGreaterThan(cout);
     }

     @Override
     public Long countProjetByDate(LocalDate d1, LocalDate d2){
        return projetRepository.countByProjetDetail_DateDebutBetween(d1,d2);
     }
}
