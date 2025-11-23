package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CarteFideliteResponse {
    private long idCarteFidelite;
    private int pointsAccumules;
    private LocalDate dateCreation;
    private Long clientId; // ou éventuellement le nom du client si tu veux l’afficher
}
