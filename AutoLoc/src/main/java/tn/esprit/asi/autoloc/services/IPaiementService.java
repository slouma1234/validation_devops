package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Paiement;

import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement paiement);
    void supprimerPaiement(Long idPaiement);
    Paiement modifierPaiement(Paiement paiement);
    List<Paiement> afficherListe();
    Paiement PaiementParId(Long idPaiement);
    List<Paiement> ajouterListe(List<Paiement> paiements);
}
