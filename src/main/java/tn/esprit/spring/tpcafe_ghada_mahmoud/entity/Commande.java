package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="commande")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@RequiredArgsConstructor tstaaml maaha not null mosh besh nekhdmou biha besh nekhdmou bl builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode

public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idCommande;
    @Column(name = "totalCommande")

    private float totalCommande;
    @Temporal(TemporalType.DATE)
    private LocalDate dateCommande;

    @Enumerated(EnumType.ORDINAL)
    private StatusCommande statuCommande;
    @ManyToOne
    Client client;
    @OneToMany(mappedBy = "commande")
    List<Detail_Commande> detail_commande;
}

