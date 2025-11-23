package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.TypeArticle;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ArticleRequest {
    private String nomArticle;
    private Double prixArticle;
    private TypeArticle typeArticle;
}
