package tn.esprit.spring.tpcafe_ghada_mahmoud.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="client")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@RequiredArgsConstructor tstaaml maaha not null mosh besh nekhdmou biha besh nekhdmou bl builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode

public class Client {
        @Id
        @GeneratedValue(strategy= GenerationType.IDENTITY)
        private long idClient;

        @Column(name="nom")

        private String nom;

        @Column(name="prenom")

        private String prenom;

        @Temporal(TemporalType.DATE)
        private LocalDate dateNaissance;

        @OneToOne(mappedBy = "clients")
        CarteFidelite carte;
        @OneToOne
        Adresse adresse;
        @OneToMany(mappedBy = "client")
        List<Commande>c;

        public void setIdClient(long idClient) {
                this.idClient = idClient;
        }

        public void setNom(String nom) {
                this.nom = nom;
        }

        public void setPrenom(String prenom) {
                this.prenom = prenom;
        }

        public void setDateNaissance(LocalDate dateNaissance) {
                this.dateNaissance = dateNaissance;
        }

        public void setCarte(CarteFidelite carte) {
                this.carte = carte;
        }

        public void setAdresse(Adresse adresse) {
                this.adresse = adresse;
        }

        public void setC(List<Commande> c) {
                this.c = c;
        }
}
