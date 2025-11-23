package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Adresse;

import java.util.List;
import java.util.Optional;

public interface IAdressService {

    // --- Méthodes avec Entité (existantes) ---
    Adresse addAdress(Adresse a);
    List<Adresse> addAdresses(List<Adresse> adresses);
    Optional<Adresse> getAdresseById(Long id);
    List<Adresse> getAllAdresses();
    Adresse updateAdresse(Adresse adresse);
    void deleteAdresseById(Long id);
    long countAdresses();
    boolean existsAdresseById(Long id);

    // --- Nouvelles méthodes avec DTO ---
    AdresseResponse addAdresseDTO(AdresseRequest request);
    List<AdresseResponse> getAllAdressesDTO();
}
