package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Commande;
import java.util.List;
import java.util.Optional;

public interface ICommandeService {
    Commande addCommande(Commande commande);
    List<Commande> addCommandes(List<Commande> commandes);
    Optional<Commande> getCommandeById(Long id);
    List<Commande> getAllCommandes();

    void deleteAllCommandes();

    Commande updateCommande(Commande commande);
    void deleteCommandeById(Long id);
    long countCommandes();
    boolean existsCommandeById(Long id);

    // --- Méthodes avec DTO ---
    CommandeResponse addCommandeDTO(CommandeRequest request);
    List<CommandeResponse> getAllCommandesDTO();
    CommandeResponse getCommandeByIdDTO(Long id);
    CommandeResponse updateCommandeDTO(Long id, CommandeRequest request);
}
