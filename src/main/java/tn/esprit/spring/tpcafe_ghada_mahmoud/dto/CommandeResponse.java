package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.StatusCommande;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CommandeResponse {
    private Long idCommande;
    private Float totalCommande;
    private LocalDate dateCommande;
    private StatusCommande statuCommande;
    
    // Relations : on renvoie seulement les identifiants
    private Long clientId;
    private List<Long> detailCommandeIds;
}

