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
public class CarteFideliteRequest {
    private int pointsAccumules;
    private LocalDate dateCreation;
    private Long clientId; // 🔹 on utilise l’ID du client, pas tout l’objet
}
