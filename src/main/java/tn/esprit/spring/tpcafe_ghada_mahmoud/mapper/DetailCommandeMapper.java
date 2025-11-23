package tn.esprit.spring.tpcafe_ghada_mahmoud.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Detail_Commande;

@Mapper(componentModel = "spring")
public interface DetailCommandeMapper {

    // 🔹 Conversion du DTO (request) vers l'entité Detail_Commande
    @Mapping(target = "idDetailCommande", ignore = true)  // ID auto-généré
    @Mapping(target = "article", ignore = true)           // Géré manuellement dans le service
    @Mapping(target = "commande", ignore = true)          // Géré manuellement dans le service
    Detail_Commande toEntity(DetailCommandeRequest request);

    // 🔹 Conversion de l'entité Detail_Commande vers le DTO (response)
    @Mapping(target = "articleId", source = "article.idArticle")
    @Mapping(target = "commandeId", source = "commande.idCommande")
    DetailCommandeResponse toResponse(Detail_Commande detailCommande);
}

