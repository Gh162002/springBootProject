package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.CarteFidelite;

import java.util.List;
import java.util.Optional;

public interface ICarteFideliteService {

    CarteFidelite addCarte(CarteFidelite carte);

    List<CarteFidelite> addCartes(List<CarteFidelite> cartes);

    Optional<CarteFidelite> getCarteById(Long id);

    List<CarteFidelite> getAllCartes();

    CarteFidelite updateCarte(CarteFidelite carte);

    void deleteCarteById(Long id);

    long countCartes();

    void deleteAllCartes();

    boolean existsCarteById(Long id);

    // --- 🆕 Méthodes avec DTO ---
    CarteFideliteResponse addCarteDTO(CarteFideliteRequest request);
    List<CarteFideliteResponse> getAllCartesDTO();
}
