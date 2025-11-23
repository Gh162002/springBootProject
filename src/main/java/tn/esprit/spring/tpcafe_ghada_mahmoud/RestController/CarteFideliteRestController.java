package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.CarteFidelite;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.ICarteFideliteService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/carteF")
@RequiredArgsConstructor
public class CarteFideliteRestController {

    private final ICarteFideliteService carteFideliteService;

    @GetMapping
    public List<CarteFidelite> getAllCartes() {
        return carteFideliteService.getAllCartes();
    }
    // ✅ DELETE all
    @DeleteMapping
    public void deleteAllCartes() {
        carteFideliteService.deleteAllCartes();
    }

    @GetMapping("/{id}")
    public Optional<CarteFidelite> getCarteById(@PathVariable Long id) {
        return carteFideliteService.getCarteById(id);
    }

    @PostMapping
    public CarteFidelite addCarte(@RequestBody CarteFidelite carte) {
        return carteFideliteService.addCarte(carte);
    }

    @PostMapping("/batch")
    public List<CarteFidelite> addCartes(@RequestBody List<CarteFidelite> cartes) {
        return carteFideliteService.addCartes(cartes);
    }

    @PutMapping
    public CarteFidelite updateCarte(@RequestBody CarteFidelite carte) {
        return carteFideliteService.updateCarte(carte);
    }

    @DeleteMapping("/{id}")
    public void deleteCarte(@PathVariable Long id) {
        carteFideliteService.deleteCarteById(id);
    }

    @GetMapping("/count")
    public long countCartes() {
        return carteFideliteService.countCartes();
    }

    @GetMapping("/exists/{id}")
    public boolean existsCarte(@PathVariable Long id) {
        return carteFideliteService.existsCarteById(id);
    }
}
