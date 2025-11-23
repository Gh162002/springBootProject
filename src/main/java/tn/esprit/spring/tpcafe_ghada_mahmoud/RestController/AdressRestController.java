package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Adresse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.IAdressService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/adresse")
@AllArgsConstructor
public class AdressRestController {

    private final IAdressService adressService;

    // ------------------ CREATE ------------------
    @PostMapping
    public Adresse addAdresse(@RequestBody Adresse adresse) {
        return adressService.addAdress(adresse);
    }

    @PostMapping("/batch")
    public List<Adresse> addAdresses(@RequestBody List<Adresse> adresses) {
        return adressService.addAdresses(adresses);
    }

    // ------------------ READ ------------------
    @GetMapping
    public List<Adresse> getAllAdresses() {
        return adressService.getAllAdresses();
    }

    @GetMapping("/{id}")
    public Optional<Adresse> getAdresseById(@PathVariable Long id) {
        return adressService.getAdresseById(id);
    }

    // ------------------ UPDATE ------------------
    @PutMapping("/{id}")
    public Adresse updateAdresse(@PathVariable Long id, @RequestBody Adresse adresse) {
        adresse.setIdAdresse(id);
        return adressService.updateAdresse(adresse);
    }

    // ------------------ DELETE ------------------
    @DeleteMapping("/{id}")
    public void deleteAdresseById(@PathVariable Long id) {
        adressService.deleteAdresseById(id);
    }

    // ------------------ COUNT & EXISTS ------------------
    @GetMapping("/count")
    public long countAdresses() {
        return adressService.countAdresses();
    }

    @GetMapping("/exists/{id}")
    public boolean existsAdresse(@PathVariable Long id) {
        return adressService.existsAdresseById(id);
    }

    // ------------------ DTO ENDPOINTS ------------------

    // 🔹 Ajouter une adresse avec DTO (utilise AdresseRequest)
    @PostMapping("/dto")
    public AdresseResponse addAdresseDTO(@RequestBody AdresseRequest request) {
        return adressService.addAdresseDTO(request);
    }

    // 🔹 Afficher toutes les adresses sous forme de DTO (utilise AdresseResponse)
    @GetMapping("/dto")
    public List<AdresseResponse> getAllAdressesDTO() {
        return adressService.getAllAdressesDTO();
    }
}
