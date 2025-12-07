package tn.esprit.tpfoyer.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tpfoyer.Services.BlocServiceImpl;
import tn.esprit.tpfoyer.entity.Bloc;

import java.util.List;

@RestController
public class BlocController {
    @Autowired
    private BlocServiceImpl blocService;

    @GetMapping("/findAllBlocs")
    public List<Bloc> findAllBlocs() {
        return blocService.findAllBloc();
    }

    @PostMapping("/addBloc")
    public void addBloc(@RequestBody Bloc bloc) {
        blocService.addBloc(bloc);
    }
}
