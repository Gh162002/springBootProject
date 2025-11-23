package tn.esprit.spring.tpcafe_ghada_mahmoud.repositories;

import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // méthodes custom si besoin
}
