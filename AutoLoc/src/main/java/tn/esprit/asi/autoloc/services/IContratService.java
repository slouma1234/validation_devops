package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Contrat;

import java.util.List;

public interface IContratService {
    Contrat ajouterContrat(Contrat contrat);
    void supprimerContrat(Long idContrat);
    Contrat modifierContrat(Contrat contrat);
    List<Contrat> afficherListe();
    Contrat ContratParId(Long idContrat);
    List<Contrat> ajouterListe(List<Contrat> contrats);
}
