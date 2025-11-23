package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="adresse")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@RequiredArgsConstructor tstaaml maaha not null mosh besh nekhdmou biha besh nekhdmou bl builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode

public class Adresse {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
    private long idAdresse;

    @Column(name="rue")

    private String rue;
    @Column(name="ville")

    private String ville;

    @Column(name="codePostal")

    private int codePostal;


}
