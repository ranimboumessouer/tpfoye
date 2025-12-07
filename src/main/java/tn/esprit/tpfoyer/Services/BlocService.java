package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.entity.Bloc;
import java.util.List;

public interface BlocService {

    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Bloc bloc);
    Bloc findBlocById(long id);
    List<Bloc> findAllBloc();
    void deleteBloc(Bloc bloc);
    Bloc getBlocByIdChambre(long idChambre);
}
