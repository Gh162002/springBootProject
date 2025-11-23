package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name="article")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idArticle;

    private String nomArticle;

    private Double prixArticle;

    @Enumerated(EnumType.STRING)
    private TypeArticle typeArticle;

    @OneToMany(mappedBy = "article")
    private List<Detail_Commande> detailsCommande;

    @ManyToMany(mappedBy = "articles")
    private List<Promotion> promotions;
}
