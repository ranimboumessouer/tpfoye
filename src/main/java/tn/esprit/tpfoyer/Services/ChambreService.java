package tn.esprit.tpfoyer.Services;
import tn.esprit.tpfoyer.entity.Chambre;
import java.util.List;
public interface ChambreService {

    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Chambre chambre);
    List<Chambre> findAllChambre();
    Chambre findChambreById(Long id);
    void deleteChambre(Long id);


}
