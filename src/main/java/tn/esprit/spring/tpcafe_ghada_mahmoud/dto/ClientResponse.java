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
public class ClientResponse {
    private long idClient;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;

    // 🔹 On peut renvoyer seulement les identifiants liés
    private Long adresseId;
    private Long carteId;
}
