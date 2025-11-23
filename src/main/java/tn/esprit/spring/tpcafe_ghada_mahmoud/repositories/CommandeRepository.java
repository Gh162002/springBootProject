package tn.esprit.spring.tpcafe_ghada_mahmoud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Commande;
@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
