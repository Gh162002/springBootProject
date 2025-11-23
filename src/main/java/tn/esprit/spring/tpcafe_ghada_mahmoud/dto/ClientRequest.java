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
public class ClientRequest {
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;

    // 🔹 Relations : on met juste les IDs (pas les objets complets)
    private Long adresseId;
    private Long carteId;
}
