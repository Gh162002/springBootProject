package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;
import java.util.List;
import java.util.Optional;

public interface IClientService {
    Client addClient(Client client);
    List<Client> addClients(List<Client> clients);
    Optional<Client> getClientById(Long id);
    List<Client> getAllClients();
    void deleteClientById(Long id);
    Client updateClient(Client client);
    void deleteAllClients();
    long countClients();
    boolean existsClientById(Long id);

    // ✅ méthodes DTO
    ClientResponse addClientDTO(ClientRequest request);
    List<ClientResponse> getAllClientsDTO();
}
