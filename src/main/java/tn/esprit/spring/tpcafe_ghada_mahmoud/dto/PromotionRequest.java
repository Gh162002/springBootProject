package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PromotionRequest {
    private String pourcentagePromotion;
    private LocalDate dateDebutPromo;
    private LocalDate dateFinPromo;
    
    // Relations : on met juste les IDs des articles
    private List<Long> articleIds;
}

