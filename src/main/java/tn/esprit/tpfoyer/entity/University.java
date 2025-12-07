package tn.esprit.tpfoyer.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Entity
@Data
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idUniversity;
    private String nomUniversity;
    private String adresse;

    @OneToOne
    private Foyer foyer;
}
