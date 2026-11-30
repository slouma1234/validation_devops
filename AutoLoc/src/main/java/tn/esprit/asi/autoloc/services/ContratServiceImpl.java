package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Contrat;

import tn.esprit.asi.autoloc.repositories.ContratRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService{

    private final ContratRepository contratRepository;

    @Override
    public Contrat ajouterContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public void supprimerContrat(Long idContrat) {
        contratRepository.deleteById(idContrat);

    }

    @Override
    public Contrat modifierContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public List<Contrat> afficherListe() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat ContratParId(Long idContrat) {
        return contratRepository.findById(idContrat).get();
    }

    @Override
    public List<Contrat> ajouterListe(List<Contrat>contrats) {
        return contratRepository.saveAll(contrats);
    }
}
