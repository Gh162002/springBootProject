package tn.esprit.spring.tpcafe_ghada_mahmoud.dto;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdresseRequest {
    private String rue;
    private int codePostal;

}
