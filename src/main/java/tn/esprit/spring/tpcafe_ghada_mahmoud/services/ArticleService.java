package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.ArticleMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.ArticleRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService implements IArticleService {

    private final ArticleRepository articleRepository;
    private final ArticleMapper articleMapper; // 💡 injection du mapper MapStruct

    @Override
    public void deleteAllArticles() {
        articleRepository.deleteAll();
    }

    @Override
    public Article addArticle(Article article) {
        return articleRepository.save(article);
    }

    @Override
    public List<Article> addArticles(List<Article> articles) {
        return articleRepository.saveAll(articles);
    }

    @Override
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    @Override
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Article updateArticle(Article article) {
        return articleRepository.save(article);
    }

    @Override
    public void deleteArticleById(Long id) {
        articleRepository.deleteById(id);
    }

    @Override
    public long countArticles() {
        return articleRepository.count();
    }

    @Override
    public boolean existsArticleById(Long id) {
        return articleRepository.existsById(id);
    }

    // --- DTO methods ---
    @Override
    public ArticleResponse addArticleDTO(ArticleRequest request) {
        Article article = articleMapper.toEntity(request);   // DTO → Entity
        Article saved = articleRepository.save(article);
        return articleMapper.toResponse(saved);              // Entity → DTO
    }

    @Override
    public List<ArticleResponse> getAllArticlesDTO() {
        List<Article> articles = articleRepository.findAll();
        List<ArticleResponse> responses = new ArrayList<>();
        for (Article article : articles) {
            responses.add(articleMapper.toResponse(article));
        }
        return responses;
    }
}
