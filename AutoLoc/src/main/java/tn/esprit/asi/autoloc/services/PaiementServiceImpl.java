package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Paiement;
import tn.esprit.asi.autoloc.repositories.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService{
    private final PaiementRepository paiementRepository;
    @Override
    public Paiement ajouterPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void supprimerPaiement(Long idPaiement) {
        paiementRepository.deleteById(idPaiement);

    }

    @Override
    public Paiement modifierPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public List<Paiement> afficherListe() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement PaiementParId(Long idPaiement) {
        return paiementRepository.findById(idPaiement).get();
    }

    @Override
    public List<Paiement> ajouterListe(List<Paiement> paiements) {
        return paiementRepository.saveAll(paiements);
    }
}
