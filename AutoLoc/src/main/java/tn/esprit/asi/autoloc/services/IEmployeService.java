package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Employe;

import java.util.List;

public interface IEmployeService {
    Employe ajouterEmploye(Employe employe);
    void supprimerEmploye(Long idEmploye);
    Employe modifierEmploye(Employe employe);
    List<Employe> afficherListe();
    Employe EmployeParId(Long idEmploye);
    List<Employe> ajouterListe(List<Employe> employes);
}
