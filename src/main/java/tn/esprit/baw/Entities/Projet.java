package tn.esprit.baw.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Entity
@Table(name="Projet")
@Getter @Setter @ToString @NoArgsConstructor @AllArgsConstructor
@Builder @EqualsAndHashCode

public class Projet {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;
    private String nom;
    @OneToOne  (cascade = CascadeType.ALL)
    @EqualsAndHashCode.Exclude
    ProjetDetail projetDetail;
    @ManyToMany(mappedBy = "projets")
    @EqualsAndHashCode.Exclude
    private Set<Equipe> equipes = new HashSet<>();
}
