package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ArticleResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;

@Mapper(componentModel = "spring")
public interface ArticleMapper {

    // 🔹 Conversion du DTO (request) vers l'entité Article
    @Mapping(target = "idArticle", ignore = true)        // ID auto-généré
    @Mapping(target = "detailsCommande", ignore = true)  // Ignorer les relations pour éviter les boucles
    @Mapping(target = "promotions", ignore = true)
    Article toEntity(ArticleRequest request);

    // 🔹 Conversion de l'entité Article vers le DTO (response)
    ArticleResponse toResponse(Article article);
}
