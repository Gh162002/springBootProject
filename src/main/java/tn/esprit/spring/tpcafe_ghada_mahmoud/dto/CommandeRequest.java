package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.StatusCommande;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CommandeRequest {
    private Float totalCommande;
    private LocalDate dateCommande;
    private StatusCommande statuCommande;
    
    // Relations : on met juste les IDs
    private Long clientId;
}

