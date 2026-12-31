package tn.esprit.baw.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Entity
@Table(name="Equipe")
@Getter @Setter @ToString @NoArgsConstructor @AllArgsConstructor
@Builder

public class Equipe {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;
    private String nom;
    //@Enumerated(EnumType.STRING)
    //@Column(columnDefinition = "ENUM('DAS','CCE','SAAS')")
    private String specialite;
    @ManyToOne  (cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @EqualsAndHashCode.Exclude
    Entreprise entreprise;
    @ManyToMany
    @EqualsAndHashCode.Exclude
    private Set<Projet> projets = new HashSet<>();


}
