package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.ICommandeService;

import java.util.List;

@RestController
@RequestMapping("/commande")
@RequiredArgsConstructor
public class CommandeRestController {

    private final ICommandeService commandeService;

    // ✅ Get all commandes (DTO)
    @GetMapping
    public List<CommandeResponse> getAllCommandes() {
        return commandeService.getAllCommandesDTO();
    }

    // ✅ Get commande by ID (DTO)
    @GetMapping("/{id}")
    public CommandeResponse getCommandeById(@PathVariable Long id) {
        return commandeService.getCommandeByIdDTO(id);
    }

    // ✅ Delete all commandes
    @DeleteMapping
    public void deleteAllCommandes() {
        commandeService.deleteAllCommandes();
    }

    // ✅ Add new commande (DTO)
    @PostMapping
    public CommandeResponse addCommande(@RequestBody CommandeRequest request) {
        return commandeService.addCommandeDTO(request);
    }

    // ✅ Update commande (DTO)
    @PutMapping("/{id}")
    public CommandeResponse updateCommande(@PathVariable Long id, @RequestBody CommandeRequest request) {
        return commandeService.updateCommandeDTO(id, request);
    }

    // ✅ Delete commande
    @DeleteMapping("/{id}")
    public void deleteCommande(@PathVariable Long id) {
        commandeService.deleteCommandeById(id);
    }
}
