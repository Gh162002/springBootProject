package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.IPromotionService;

import java.util.List;

@RestController
@RequestMapping("/promotion")
@RequiredArgsConstructor
public class PromotionRestController {

    private final IPromotionService promotionService;

    // ✅ GET — récupérer toutes les promotions (DTO)
    @GetMapping
    public List<PromotionResponse> getAllPromotions() {
        return promotionService.getAllPromotionsDTO();
    }

    // ✅ DELETE all promotions
    @DeleteMapping
    public void deleteAllPromotions() {
        promotionService.deleteAllPromotions();
    }

    // ✅ POST — ajouter une promotion (DTO)
    @PostMapping
    public PromotionResponse addPromotion(@RequestBody PromotionRequest request) {
        return promotionService.addPromotionDTO(request);
    }

    // ✅ PUT — modifier une promotion existante (DTO)
    @PutMapping("/{id}")
    public PromotionResponse updatePromotion(@PathVariable Long id, @RequestBody PromotionRequest request) {
        return promotionService.updatePromotionDTO(id, request);
    }

    // ✅ DELETE — supprimer une promotion par ID
    @DeleteMapping("/{id}")
    public void deletePromotion(@PathVariable Long id) {
        promotionService.deletePromotionById(id);
    }

    // ✅ GET — récupérer une promotion par ID (DTO)
    @GetMapping("/{id}")
    public PromotionResponse getPromotionById(@PathVariable Long id) {
        return promotionService.getPromotionByIdDTO(id);
    }
    @PutMapping("/{idPromo}/article/{idArticle}")
    public void affecterPromotionAArticle(@PathVariable long idArticle, @PathVariable long idPromo) {
        promotionService.affecterPromotionAArticle(idArticle, idPromo);
    }

    @PutMapping("/{idPromo}/remove-article/{idArticle}")
    public void desaffecterPromotionDUnArticle(@PathVariable long idArticle, @PathVariable long idPromo) {
        promotionService.desaffecterPromotionDUnArticle(idArticle, idPromo);
    }
}
