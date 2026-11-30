package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Agence;
import tn.esprit.asi.autoloc.repositories.AgenceRepository;
import tn.esprit.asi.autoloc.repositories.ReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService{

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence Agence) {
        return agenceRepository.save(Agence);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);

    }

    @Override
    public Agence modifierAgence(Agence Agence) {
        return agenceRepository.save(Agence);
    }

    @Override
    public List<Agence> afficherListe() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence AgenceParId(Long idAgence) {
        return agenceRepository.findById(idAgence).get();
    }

    @Override
    public List<Agence> ajouterListe(List<Agence> Agences) {
        return agenceRepository.saveAll(Agences);
    }
}
