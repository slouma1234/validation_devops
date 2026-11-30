package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    void supprimerVehicule(Long idVehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> afficherListe();
    Vehicule VehiculeParId(Long idVehicule);
    List<Vehicule> ajouterListe(List<Vehicule> vehicules);
    Vehicule affecter(String im , Equipement e);
}
