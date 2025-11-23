package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Commande;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.CommandeMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.ClientRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.CommandeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommandeService implements ICommandeService {

    private final CommandeRepository commandeRepository;
    private final CommandeMapper commandeMapper;
    private final ClientRepository clientRepository;

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public List<Commande> addCommandes(List<Commande> commandes) {
        return commandeRepository.saveAll(commandes);
    }

    @Override
    public Optional<Commande> getCommandeById(Long id) {
        return commandeRepository.findById(id);
    }

    @Override
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }
    @Override
    public void deleteAllCommandes() {
        commandeRepository.deleteAll();
    }

    @Override
    public Commande updateCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public void deleteCommandeById(Long id) {
        commandeRepository.deleteById(id);
    }

    @Override
    public long countCommandes() {
        return commandeRepository.count();
    }

    @Override
    public boolean existsCommandeById(Long id) {
        return commandeRepository.existsById(id);
    }

    // --- Méthodes avec DTO ---
    @Override
    public CommandeResponse addCommandeDTO(CommandeRequest request) {
        Commande commande = commandeMapper.toEntity(request);
        
        // Charger le client si l'ID est fourni
        if (request.getClientId() != null) {
            Client client = clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId()));
            commande.setClient(client);
        }
        
        Commande saved = commandeRepository.save(commande);
        return commandeMapper.toResponse(saved);
    }

    @Override
    public List<CommandeResponse> getAllCommandesDTO() {
        List<Commande> commandes = commandeRepository.findAll();
        List<CommandeResponse> responses = new ArrayList<>();
        for (Commande commande : commandes) {
            responses.add(commandeMapper.toResponse(commande));
        }
        return responses;
    }

    @Override
    public CommandeResponse getCommandeByIdDTO(Long id) {
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found with id: " + id));
        return commandeMapper.toResponse(commande);
    }

    @Override
    public CommandeResponse updateCommandeDTO(Long id, CommandeRequest request) {
        Commande existingCommande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found with id: " + id));
        
        // Mettre à jour les champs
        existingCommande.setTotalCommande(request.getTotalCommande());
        existingCommande.setDateCommande(request.getDateCommande());
        existingCommande.setStatuCommande(request.getStatuCommande());
        
        // Mettre à jour le client si l'ID est fourni
        if (request.getClientId() != null) {
            Client client = clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId()));
            existingCommande.setClient(client);
        }
        
        Commande updated = commandeRepository.save(existingCommande);
        return commandeMapper.toResponse(updated);
    }
}
