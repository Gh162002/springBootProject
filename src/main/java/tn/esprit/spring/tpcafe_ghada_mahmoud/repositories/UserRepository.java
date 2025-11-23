package tn.esprit.spring.tpcafe_ghada_mahmoud.repositories;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

public interface UserRepository {
    //select * from user where nom=...
    List<User>findByNom(String n);
    List<User>getByNom(String n);
    List<User>searchByNom(String n);
    List<User>readByNom(String n);
    List<User>queryByNom(String n);


    //select * from User where nom=... & prenom=...
    List<User>findByNomAndPrenom(String n,String p);

    //slect * from User where nom=... (Accepter Majus)
    List<User>findByNomIgnoreCase(String n);

    //slect * from User where nom like
    List<User>findByNomLike(String n);
    List<User>findByNomContains(String n);
    List<User>findByNomContaining(String n);
    List<User>findByNomIsContaining(String n);

    List<User>findByNomStartWith(String n);
    List<User>findByNomStartingtWith(String n);
    List<User>findByNomIsStartingtWith(String n);

    List<User>findByNomEndtWith(String n);
    List<User>findByNomEndingtWith(String n);
    List<User>findByNomIsEndingtWith(String n);

    List<User>findByCinBetween(long l);
    List<User>findByCinGreaterThanAndLessThan(long l);
    //>=
    List<User>findByCinGreaterThan(long l);
    //<
    List<User>findByCinLessThan(long l);
    //<=
    List<User>findByCinThanEqual(long l);


    List<User>readByNaissanceAfter(LocalDate date );
    List<User>readByNaissanceGreaterThan(LocalDate date);

    List<User>readByNaissanceBefore(LocalDate date);
    List<User>readByNaissanceLessThan(LocalDate dat);
    List<User>readByNaissanceBetween(LocalDate dateMin, LocalDate dateMax);



}
