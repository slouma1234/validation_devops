package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Client;
import tn.esprit.asi.autoloc.repositories.ClientRepository;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService{
    private final ClientRepository clientRepository;
    @Override
    public Client ajouterClient(Client Client) {
        return clientRepository.save(Client);
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);

    }

    @Override
    public Client modifierClient(Client Client) {
        return clientRepository.save(Client);
    }

    @Override
    public List<Client> afficherListe() {
        return clientRepository.findAll();
    }

    @Override
    public Client ClientParId(Long idClient) {
        return clientRepository.findById(idClient).get();
    }

    @Override
    public List<Client> ajouterListe(List<Client> Clients) {
        return clientRepository.saveAll(Clients);
    }
}
