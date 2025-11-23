package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CarteFideliteResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.CarteFidelite;

@Mapper(componentModel = "spring")
public interface CarteFideliteMapper {

    // 🔹 Convertit le DTO (request) vers l’entité (entity)
    @Mapping(target = "idCarteFidelite", ignore = true)   // l’ID est auto-généré
    @Mapping(target = "clients", ignore = true)           // on ignore la relation pour éviter les boucles
    CarteFidelite toEntity(CarteFideliteRequest request);

    // 🔹 Convertit l’entité vers le DTO (response)
    // on récupère l’ID du client (clients.idClient) si la relation existe
    @Mapping(target = "clientId", source = "clients.idClient")
    CarteFideliteResponse toResponse(CarteFidelite carte);
}
