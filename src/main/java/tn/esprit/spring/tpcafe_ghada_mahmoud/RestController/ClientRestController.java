package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.IClientService;

import java.util.List;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService clientService;

    // ✅ Get all clients
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    // ✅ Get client by ID
    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.getClientById(id).orElse(null);
    }
    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client clientDetails) {
        clientDetails.setIdClient(id); // s'assurer que l'ID correspond
        return clientService.updateClient(clientDetails);
    }
    // ✅ DELETE all clients
    @DeleteMapping
    public void deleteAllClients() {
        clientService.deleteAllClients();
    }

    // ✅ Add new client
    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    // ✅ Update client


    // ✅ Delete client
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClientById(id);
    }
}
