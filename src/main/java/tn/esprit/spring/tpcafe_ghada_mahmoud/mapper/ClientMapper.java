package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.ClientResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // 🔹 DTO → Entity
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "carte", ignore = true)
    @Mapping(target = "adresse", ignore = true)
    @Mapping(target = "c", ignore = true)
    Client toEntity(ClientRequest request);

    // 🔹 Entity → DTO
    @Mapping(target = "adresseId", source = "adresse.idAdresse")
    @Mapping(target = "carteId", source = "carte.idCarteFidelite")
    ClientResponse toResponse(Client client);
}
