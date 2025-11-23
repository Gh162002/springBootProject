package tn.esprit.spring.tpcafe_ghada_mahmoud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {


}
