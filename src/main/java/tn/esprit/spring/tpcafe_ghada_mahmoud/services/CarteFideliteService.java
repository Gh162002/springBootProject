package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.CarteFidelite;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.CarteFideliteMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.CarteFideliteRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarteFideliteService implements ICarteFideliteService {

    private final CarteFideliteRepository carteFideliteRepository;
    private final CarteFideliteMapper carteFideliteMapper;

    @Override
    public CarteFidelite addCarte(CarteFidelite carte) {
        return carteFideliteRepository.save(carte);
    }

    @Override
    public List<CarteFidelite> addCartes(List<CarteFidelite> cartes) {
        return carteFideliteRepository.saveAll(cartes);
    }

    @Override
    public Optional<CarteFidelite> getCarteById(Long id) {
        return carteFideliteRepository.findById(id);
    }

    @Override
    public List<CarteFidelite> getAllCartes() {
        return carteFideliteRepository.findAll();
    }

    @Override
    public CarteFidelite updateCarte(CarteFidelite carte) {
        return carteFideliteRepository.save(carte);
    }

    @Override
    public void deleteCarteById(Long id) {
        carteFideliteRepository.deleteById(id);
    }

    @Override
    public long countCartes() {
        return carteFideliteRepository.count();
    }

    @Override
    public void deleteAllCartes() {
        carteFideliteRepository.deleteAll();
    }

    @Override
    public boolean existsCarteById(Long id) {
        return carteFideliteRepository.existsById(id);
    }

    // --- 🆕 Méthodes DTO ---
    @Override
    public CarteFideliteResponse addCarteDTO(CarteFideliteRequest request) {
        CarteFidelite carte = carteFideliteMapper.toEntity(request);
        CarteFidelite saved = carteFideliteRepository.save(carte);
        return carteFideliteMapper.toResponse(saved);
    }

    @Override
    public List<CarteFideliteResponse> getAllCartesDTO() {
        List<CarteFidelite> cartes = carteFideliteRepository.findAll();
        List<CarteFideliteResponse> responses = new ArrayList<>();
        for (CarteFidelite carte : cartes) {
            responses.add(carteFideliteMapper.toResponse(carte));
        }
        return responses;
    }
}
