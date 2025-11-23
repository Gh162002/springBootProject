package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;

import java.util.List;
import java.util.Optional;

public interface IArticleService {
    void deleteAllArticles();

    Article addArticle(Article article);

    List<Article> addArticles(List<Article> articles);

    Optional<Article> getArticleById(Long id);

    List<Article> getAllArticles();

    Article updateArticle(Article article);

    void deleteArticleById(Long id);

    long countArticles();

    boolean existsArticleById(Long id);

    // --- Nouvelles méthodes avec DTO ---
    ArticleResponse addArticleDTO(ArticleRequest request);
    List<ArticleResponse> getAllArticlesDTO();
}
