package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;


import java.time.LocalDate;
@Entity
@Table(name="carteFidelite")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@RequiredArgsConstructor tstaaml maaha not null mosh besh nekhdmou biha besh nekhdmou bl builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode

public class CarteFidelite {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long idCarteFidelite;
    @Column(name="pointsAccumules")

    private int pointsAccumules;
    @Temporal(TemporalType.DATE)

    private LocalDate dateCreation;
    @OneToOne
    Client clients;



}
