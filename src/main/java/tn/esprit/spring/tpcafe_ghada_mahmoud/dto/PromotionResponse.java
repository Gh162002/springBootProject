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
public class PromotionResponse {
    private Long idPromotion;
    private String pourcentagePromotion;
    private LocalDate dateDebutPromo;
    private LocalDate dateFinPromo;
    
    // Relations : on renvoie seulement les identifiants des articles
    private List<Long> articleIds;
}

