package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.repositories.EquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService{
    private final EquipementRepository equipementRepository;
    @Override
    public Equipement ajouterEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public void supprimerEquipement(Long idEquipement) {
        equipementRepository.deleteById(idEquipement);

    }

    @Override
    public Equipement modifierEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public List<Equipement> afficherListe() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement EquipementParId(Long idEquipement) {
        return equipementRepository.findById(idEquipement).get();
    }

    @Override
    public List<Equipement> ajouterListe(List<Equipement> equipements) {
        return equipementRepository.saveAll(equipements);
    }
}
