package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.entities.Vehicule;
import tn.esprit.asi.autoloc.repositories.EquipementRepository;
import tn.esprit.asi.autoloc.repositories.VehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService{
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);

    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherListe() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule VehiculeParId(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).get();
    }

    @Override
    public List<Vehicule> ajouterListe(List<Vehicule> vehicules) {
        return vehiculeRepository.saveAll(vehicules);
    }

    @Override
    public Vehicule affecter(String im, Equipement e) {
        Vehicule ve=vehiculeRepository.findByImmatriculation(im);
        Equipement eq=equipementRepository.save(e);
        ve.getEquipements().add(eq);
        return vehiculeRepository.save(ve);

    }
}
