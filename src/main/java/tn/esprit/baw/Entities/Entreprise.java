package tn.esprit.baw.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="T-Entreprise")
@Getter @Setter @ToString @NoArgsConstructor @AllArgsConstructor
@Builder


public class Entreprise {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;
    private String nom;
    @Column(name="entrepriseAdresse")
    private String adresse;
    @OneToMany(mappedBy = "entreprise", cascade = CascadeType.ALL)
    @EqualsAndHashCode.Exclude
    Set<Equipe> equipes = new HashSet<>();

}
