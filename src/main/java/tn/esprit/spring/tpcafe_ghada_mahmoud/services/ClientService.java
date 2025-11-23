package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Adresse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.CarteFidelite;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.ClientMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.AdressRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.CarteFideliteRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.ClientRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService implements IClientService {

    private final ClientRepository clientRepository;
    private final AdressRepository adressRepository;
    private final CarteFideliteRepository carteFideliteRepository;
    private final ClientMapper clientMapper;

    // ✅ CRUD classique
    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> addClients(List<Client> clients) {
        return clientRepository.saveAll(clients);
    }

    @Override
    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void deleteClientById(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public void deleteAllClients() {
        clientRepository.deleteAll();
    }

    @Override
    public long countClients() {
        return clientRepository.count();
    }

    @Override
    public boolean existsClientById(Long id) {
        return clientRepository.existsById(id);
    }

    // ✅ Méthodes avec DTOs

    @Override
    public ClientResponse addClientDTO(ClientRequest request) {
        Client client = clientMapper.toEntity(request);

        // 🔹 Lier l'adresse si l'ID existe
        if (request.getAdresseId() != null) {
            adressRepository.findById(request.getAdresseId()).ifPresent(client::setAdresse);
        }

        // 🔹 Lier la carte fidélité si l'ID existe
        if (request.getCarteId() != null) {
            carteFideliteRepository.findById(request.getCarteId()).ifPresent(client::setCarte);
        }

        Client saved = clientRepository.save(client);
        return clientMapper.toResponse(saved);
    }

    @Override
    public List<ClientResponse> getAllClientsDTO() {
        List<Client> clients = clientRepository.findAll();
        List<ClientResponse> responses = new ArrayList<>();
        for (Client c : clients) {
            responses.add(clientMapper.toResponse(c));
        }
        return responses;
    }
}
