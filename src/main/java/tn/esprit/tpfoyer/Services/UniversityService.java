package tn.esprit.tpfoyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.University;

import java.util.List;

public interface UniversityService {
    List<University> retrieveAllUniversity();
    University addUniversity(University u);
    University updateUniversity(University u);
    void deleteUniversity(Long id);
    University retrieveUniversity(Long id);
}
