package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.PromotionResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Promotion;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PromotionMapper {

    // 🔹 Conversion du DTO (request) vers l'entité Promotion
    @Mapping(target = "idPromotion", ignore = true)        // ID auto-généré
    @Mapping(target = "articles", ignore = true)          // Géré manuellement dans le service
    Promotion toEntity(PromotionRequest request);

    // 🔹 Conversion de l'entité Promotion vers le DTO (response)
    @Mapping(target = "articleIds", source = "articles", qualifiedByName = "articlesToIds")
    PromotionResponse toResponse(Promotion promotion);

    @Named("articlesToIds")
    default List<Long> articlesToIds(List<Article> articles) {
        if (articles == null) {
            return null;
        }
        return articles.stream()
                .map(Article::getIdArticle)
                .collect(Collectors.toList());
    }
}

