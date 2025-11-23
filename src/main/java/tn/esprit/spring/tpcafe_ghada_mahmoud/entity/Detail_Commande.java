package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "detailCommande")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@RequiredArgsConstructor tstaaml maaha not null mosh besh nekhdmou biha besh nekhdmou bl builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode

public class Detail_Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long idDetailCommande;
    @Column(name = "quantiteArticle")
    private int quantiteArticle;
    @Column(name = "sousTotalDetailArticle")
    private float sousTotalDetailArticle;
    @Column(name = "sousTotalDetailCommandeApresPromo")
    private float sousTotalDetailCommandeApresPromo;
    @ManyToOne
    Article article;
@ManyToOne
    Commande commande;

}
