package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Promotion;

import java.util.List;
import java.util.Optional;

public interface IPromotionService {
    Promotion addPromotion(Promotion promotion);

    List<Promotion> addPromotions(List<Promotion> promotions);

    void deleteAllPromotions();

    Optional<Promotion> getPromotionById(Long id);

    List<Promotion> getAllPromotions();

    Promotion updatePromotion(Promotion promotion);

    void deletePromotionById(Long id);

    long countPromotions();

    boolean existsPromotionById(Long id);

    // --- Méthodes avec DTO ---
    PromotionResponse addPromotionDTO(PromotionRequest request);
    List<PromotionResponse> getAllPromotionsDTO();
    PromotionResponse getPromotionByIdDTO(Long id);
    PromotionResponse updatePromotionDTO(Long id, PromotionRequest request);

    void affecterPromotionAArticle(long idArticle, long idPromo);

    void desaffecterPromotionDUnArticle(long idArticle, long idPromo);
}
