package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.entity.Etudiant;

import java.util.List;

public interface EtudiantService {
    Etudiant addEtudiant(Etudiant etudiant);
    Etudiant updateEtudiant(Etudiant etudiant);
    List<Etudiant> findAllEtudiants();
    Etudiant findEtudiantById(Long id);
    void deleteEtudiant(Long id);

}
