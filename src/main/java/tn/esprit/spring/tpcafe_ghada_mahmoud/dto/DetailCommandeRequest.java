package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DetailCommandeRequest {
    private Integer quantiteArticle;
    private Float sousTotalDetailArticle;
    private Float sousTotalDetailCommandeApresPromo;
    
    // Relations : on met juste les IDs
    private Long articleId;
    private Long commandeId;
}

