package tn.esprit.baw.Service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.baw.Entities.Projet;
import tn.esprit.baw.Entities.ProjetDTO;
import tn.esprit.baw.Entities.ProjetDetail;
import tn.esprit.baw.Entities.ProjetDetailDTO;

@Mapper(componentModel = "spring")
public interface ProjetMapper {
    @Mapping(target="libelleProjet",source = "nom")
    @Mapping(target="descriptionProjetDetail",source = "projetDetail.description")
    ProjetDTO convertToProjetDTO(Projet projet);

}
