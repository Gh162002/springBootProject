package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.AdresseResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Adresse;

@Mapper(componentModel = "spring")
public interface AdresseMapper {
    // Mapping de DTO vers entité
    @Mapping(target = "idAdresse", ignore = true) // car généré automatiquement
    Adresse toEntity(AdresseRequest request);

    // Mapping d’entité vers DTO
    AdresseResponse toResponse(Adresse adresse);
}
