package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Employe;
import tn.esprit.asi.autoloc.repositories.ClientRepository;
import tn.esprit.asi.autoloc.repositories.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService{
    private final EmployeRepository employeRepository;
    @Override
    public Employe ajouterEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void supprimerEmploye(Long idEmploye) {
        employeRepository.deleteById(idEmploye);

    }

    @Override
    public Employe modifierEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> afficherListe() {
        return employeRepository.findAll();
    }

    @Override
    public Employe EmployeParId(Long idEmploye) {
        return  employeRepository.findById(idEmploye).get();
    }

    @Override
    public List<Employe> ajouterListe(List<Employe> employes) {
        return employeRepository.saveAll(employes);
    }
}
