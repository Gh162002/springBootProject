package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.IArticleService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/article")
@AllArgsConstructor
public class ArticleRestController {

    private final IArticleService articleService;

    // ------------------ CREATE ------------------
    @PostMapping
    public Article addArticle(@RequestBody Article article) {
        return articleService.addArticle(article);
    }

    @PostMapping("/batch")
    public List<Article> addArticles(@RequestBody List<Article> articles) {
        return articleService.addArticles(articles);
    }

    // ------------------ READ ------------------
    @GetMapping
    public List<Article> getAllArticles() {
        return articleService.getAllArticles();
    }

    @GetMapping("/{id}")
    public Optional<Article> getArticleById(@PathVariable Long id) {
        return articleService.getArticleById(id);
    }

    // ------------------ UPDATE ------------------
    @PutMapping("/{id}")
    public Article updateArticle(@PathVariable Long id, @RequestBody Article article) {
        article.setIdArticle(id);
        return articleService.updateArticle(article);
    }

    // ------------------ DELETE ------------------
    @DeleteMapping("/{id}")
    public void deleteArticleById(@PathVariable Long id) {
        articleService.deleteArticleById(id);
    }
    // ------------------ DELETE ------------------
    @DeleteMapping
    public void deleteAllArticles() {
        articleService.deleteAllArticles();
    }

    // ------------------ COUNT & EXISTS ------------------
    @GetMapping("/count")
    public long countArticles() {
        return articleService.countArticles();
    }


}
