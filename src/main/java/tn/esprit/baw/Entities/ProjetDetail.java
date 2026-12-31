package tn.esprit.baw.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="TableDetailProjet")
@Getter @Setter @ToString @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode
public class ProjetDetail {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;
    private String description;
    private String technologie;
    private Long coutProvisoire;
    @Column(name="dateDebutProjet")
    private LocalDate dateDebut;
    @OneToOne(mappedBy = ("projetDetail"))
    @EqualsAndHashCode.Exclude
    Projet projet;



}
