package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.entity.Foyer;

import java.util.List;

public interface FoyerService {
    List<Foyer> findAllFoyers();
    Foyer addFoyer(Foyer foyer);
    Foyer updateFoyer(Foyer foyer);
    void deleteFoyer(Long id);
}
