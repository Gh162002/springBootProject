package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.CommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Commande;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Detail_Commande;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CommandeMapper {

    // 🔹 Conversion du DTO (request) vers l'entité Commande
    @Mapping(target = "idCommande", ignore = true)        // ID auto-généré
    @Mapping(target = "client", ignore = true)            // Géré manuellement dans le service
    @Mapping(target = "detail_commande", ignore = true)   // Ignorer les relations pour éviter les boucles
    Commande toEntity(CommandeRequest request);

    // 🔹 Conversion de l'entité Commande vers le DTO (response)
    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "detailCommandeIds", source = "detail_commande", qualifiedByName = "detailCommandeToIds")
    CommandeResponse toResponse(Commande commande);

    @Named("detailCommandeToIds")
    default List<Long> detailCommandeToIds(List<Detail_Commande> detailCommandes) {
        if (detailCommandes == null) {
            return null;
        }
        return detailCommandes.stream()
                .map(Detail_Commande::getIdDetailCommande)
                .collect(Collectors.toList());
    }
}

