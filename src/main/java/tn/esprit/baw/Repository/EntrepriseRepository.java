package tn.esprit.baw.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.baw.Entities.Entreprise;

import java.util.List;

@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    //key words
    Entreprise  findByNom(String nom);
    List<Entreprise> readByNomContainingOrderByAdresseAsc(String nom);

    //JPQL
    @Query("select e from Entreprise e where e.adresse=:AdresseE ")
    List<Entreprise> afficherEntreprise1(@Param("adresseE") String adr);

    @Query("select e from Entreprise e where e.adresse=?1 ")
    List<Entreprise> afficherEntreprise2( String adr);


    @Query(value = "select e from t-entreprise e where e.entreprise_adresse=:adresseE ",nativeQuery = true)
    List<Entreprise> afficherEntreprise3(   @Param("adresseE") String adr);
    //DTO
    @Query("select new tn.esprit.baw.Entities.EntrepriseDTO(e.nom,e.adresse)" +
    "FROM Entreprise e where e.adresse=:adresseE")
    List<Entreprise> afficherEntreprise4(   @Param("adresseE") String adr);

    @Query("select new tn.esprit.baw.Entities.EntrepriseDTO(e.nom,e.adresse) " +
    "FROM Entreprise e join e.equipes equipe where equipe.specialite=?1")
    List<Entreprise> afficherEntrepriseSelonSpecialiteEquipe(String specialite);



}
