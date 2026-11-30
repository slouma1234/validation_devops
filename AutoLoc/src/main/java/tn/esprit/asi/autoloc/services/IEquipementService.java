package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement equipement);
    void supprimerEquipement(Long idEquipement);
    Equipement modifierEquipement(Equipement equipement);
    List<Equipement> afficherListe();
    Equipement EquipementParId(Long idEquipement);
    List<Equipement> ajouterListe(List<Equipement> equipements);
}
