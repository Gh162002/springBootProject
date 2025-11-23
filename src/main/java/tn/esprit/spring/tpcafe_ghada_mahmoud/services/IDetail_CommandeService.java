package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Detail_Commande;

import java.util.List;
import java.util.Optional;

public interface IDetail_CommandeService {
    Detail_Commande addDetailCommande(Detail_Commande detailCommande);

    List<Detail_Commande> addDetailsCommande(List<Detail_Commande> details);

    Optional<Detail_Commande> getDetailCommandeById(Long id);

    List<Detail_Commande> getAllDetailsCommande();

    Detail_Commande updateDetailCommande(Detail_Commande detailCommande);

    void deleteDetailCommandeById(Long id);

    long countDetailsCommande();

    boolean existsDetailCommandeById(Long id);

    // --- Méthodes avec DTO ---
    DetailCommandeResponse addDetailCommandeDTO(DetailCommandeRequest request);
    List<DetailCommandeResponse> getAllDetailsCommandeDTO();
    DetailCommandeResponse getDetailCommandeByIdDTO(Long id);
    DetailCommandeResponse updateDetailCommandeDTO(Long id, DetailCommandeRequest request);
}
