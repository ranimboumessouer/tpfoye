package tn.esprit.tpfoyer.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.repositories.BlocRepository;

import java.util.List;

@Service
public class BlocServiceImpl {

    @Autowired
    private BlocRepository blocRepository;

    public List<Bloc> findAllBloc(){
        return blocRepository.findAll();
    }

    public Bloc findBlocById(long id){
        return blocRepository.findByIdBloc(id);
    }

    public void addBloc(Bloc bloc){
        blocRepository.save(bloc);
    }
}
