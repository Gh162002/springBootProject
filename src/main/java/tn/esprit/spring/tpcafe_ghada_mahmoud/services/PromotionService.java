package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Promotion;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.PromotionMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.ArticleRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.PromotionRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PromotionService implements IPromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionMapper promotionMapper;
    private final ArticleRepository articleRepository;

    @Override
    public Promotion addPromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public List<Promotion> addPromotions(List<Promotion> promotions) {
        return promotionRepository.saveAll(promotions);
    }
    @Override
    public void deleteAllPromotions() {
        promotionRepository.deleteAll();
    }

    @Override
    public Optional<Promotion> getPromotionById(Long id) {
        return promotionRepository.findById(id);
    }

    @Override
    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    @Override
    public Promotion updatePromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public void deletePromotionById(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public long countPromotions() {
        return promotionRepository.count();
    }

    @Override
    public boolean existsPromotionById(Long id) {
        return promotionRepository.existsById(id);
    }

    // --- Méthodes avec DTO ---
    @Override
    public PromotionResponse addPromotionDTO(PromotionRequest request) {
        Promotion promotion = promotionMapper.toEntity(request);
        
        // Charger les articles si les IDs sont fournis
        if (request.getArticleIds() != null && !request.getArticleIds().isEmpty()) {
            List<Article> articles = new ArrayList<>();
            for (Long articleId : request.getArticleIds()) {
                Article article = articleRepository.findById(articleId)
                        .orElseThrow(() -> new RuntimeException("Article not found with id: " + articleId));
                articles.add(article);
            }
            promotion.setArticles(articles);
        }
        
        Promotion saved = promotionRepository.save(promotion);
        return promotionMapper.toResponse(saved);
    }

    @Override
    public List<PromotionResponse> getAllPromotionsDTO() {
        List<Promotion> promotions = promotionRepository.findAll();
        List<PromotionResponse> responses = new ArrayList<>();
        for (Promotion promotion : promotions) {
            responses.add(promotionMapper.toResponse(promotion));
        }
        return responses;
    }

    @Override
    public PromotionResponse getPromotionByIdDTO(Long id) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Promotion not found with id: " + id));
        return promotionMapper.toResponse(promotion);
    }

    @Override
    public PromotionResponse updatePromotionDTO(Long id, PromotionRequest request) {
        Promotion existingPromotion = promotionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Promotion not found with id: " + id));
        
        // Mettre à jour les champs
        existingPromotion.setPourcentagePromotion(request.getPourcentagePromotion());
        existingPromotion.setDateDebutPromo(request.getDateDebutPromo());
        existingPromotion.setDateFinPromo(request.getDateFinPromo());
        
        // Mettre à jour les articles si les IDs sont fournis
        if (request.getArticleIds() != null) {
            List<Article> articles = new ArrayList<>();
            for (Long articleId : request.getArticleIds()) {
                Article article = articleRepository.findById(articleId)
                        .orElseThrow(() -> new RuntimeException("Article not found with id: " + articleId));
                articles.add(article);
            }
            existingPromotion.setArticles(articles);
        }
        
        Promotion updated = promotionRepository.save(existingPromotion);
        return promotionMapper.toResponse(updated);
    }
    @Override
    public void affecterPromotionAArticle(long idArticle, long idPromo) {
        Article article = articleRepository.findById(idArticle)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));
        Promotion promotion = promotionRepository.findById(idPromo)
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));

        if (article.getPromotions() == null) {
            article.setPromotions(new ArrayList<>());
        }

        // Vérifie si la promotion est déjà affectée
        if (!article.getPromotions().contains(promotion)) {
            article.getPromotions().add(promotion);
            articleRepository.save(article);
        }
    }

    @Override
    public void desaffecterPromotionDUnArticle(long idArticle, long idPromo) {
        Article article = articleRepository.findById(idArticle)
                .orElseThrow(() -> new RuntimeException("Article introuvable"));
        Promotion promotion = promotionRepository.findById(idPromo)
                .orElseThrow(() -> new RuntimeException("Promotion introuvable"));

        if (article.getPromotions() != null && article.getPromotions().contains(promotion)) {
            article.getPromotions().remove(promotion);
            articleRepository.save(article);
        }
    }
}
