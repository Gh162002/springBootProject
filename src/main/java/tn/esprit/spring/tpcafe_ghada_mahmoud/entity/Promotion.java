package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="promotion")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idPromotion;

    @Column(name = "pourcentagePromotion")
    private String pourcentagePromotion;

    private LocalDate dateDebutPromo;

    private LocalDate dateFinPromo;

    // ✅ Owning side of the ManyToMany
    @ManyToMany
    @JoinTable(
            name = "promotion_article",
            joinColumns = @JoinColumn(name = "promotion_id"),
            inverseJoinColumns = @JoinColumn(name = "article_id")
    )
    private List<Article> articles;
}
