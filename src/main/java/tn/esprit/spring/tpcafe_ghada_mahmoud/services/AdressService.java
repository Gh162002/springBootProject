package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Adresse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.AdresseMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.AdressRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AdressService implements IAdressService {

    private final AdressRepository ar;
    private final AdresseMapper adresseMapper;

    // --- Méthodes entité classiques ---
    @Override
    public Adresse addAdress(Adresse a) {
        return ar.save(a);
    }

    @Override
    public List<Adresse> addAdresses(List<Adresse> adresses) {
        return ar.saveAll(adresses);
    }

    @Override
    public Optional<Adresse> getAdresseById(Long id) {
        return ar.findById(id);
    }

    @Override
    public List<Adresse> getAllAdresses() {
        return ar.findAll();
    }

    @Override
    public Adresse updateAdresse(Adresse adresse) {
        return ar.save(adresse);
    }

    @Override
    public void deleteAdresseById(Long id) {
        ar.deleteById(id);
    }

    @Override
    public long countAdresses() {
        return ar.count();
    }

    @Override
    public boolean existsAdresseById(Long id) {
        return ar.existsById(id);
    }

    // --- Méthodes DTO avec MapStruct (sans stream) ---
    @Override
    public AdresseResponse addAdresseDTO(AdresseRequest request) {
        Adresse adresse = adresseMapper.toEntity(request);
        Adresse saved = ar.save(adresse);
        return adresseMapper.toResponse(saved);
    }

    @Override
    public List<AdresseResponse> getAllAdressesDTO() {
        List<Adresse> adresses = ar.findAll();
        List<AdresseResponse> responses = new ArrayList<>();

        for (Adresse adresse : adresses) {
            responses.add(adresseMapper.toResponse(adresse));
        }

        return responses;
    }
}
