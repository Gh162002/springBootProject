package tn.esprit.spring.tpcafe_ghada_mahmoud.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Article;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Commande;
import tn.esprit.spring.tpcafe_ghada_mahmoud.entity.Detail_Commande;
import tn.esprit.spring.tpcafe_ghada_mahmoud.mapper.DetailCommandeMapper;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.ArticleRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.CommandeRepository;
import tn.esprit.spring.tpcafe_ghada_mahmoud.repositories.DetailCommandeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class Detail_CommandeService implements IDetail_CommandeService {

    private final DetailCommandeRepository detailCommandeRepository;
    private final DetailCommandeMapper detailCommandeMapper;
    private final ArticleRepository articleRepository;
    private final CommandeRepository commandeRepository;

    @Override
    public Detail_Commande addDetailCommande(Detail_Commande detailCommande) {
        return detailCommandeRepository.save(detailCommande);
    }

    @Override
    public List<Detail_Commande> addDetailsCommande(List<Detail_Commande> details) {
        return detailCommandeRepository.saveAll(details);
    }

    @Override
    public Optional<Detail_Commande> getDetailCommandeById(Long id) {
        return detailCommandeRepository.findById(id);
    }

    @Override
    public List<Detail_Commande> getAllDetailsCommande() {
        return detailCommandeRepository.findAll();
    }
    @Override
    public Detail_Commande updateDetailCommande(Detail_Commande detailCommande) {
        return detailCommandeRepository.save(detailCommande);
    }


    @Override
    public void deleteDetailCommandeById(Long id) {
        detailCommandeRepository.deleteById(id);
    }

    @Override
    public long countDetailsCommande() {
        return detailCommandeRepository.count();
    }

    @Override
    public boolean existsDetailCommandeById(Long id) {
        return detailCommandeRepository.existsById(id);
    }

    // --- Méthodes avec DTO ---
    @Override
    public DetailCommandeResponse addDetailCommandeDTO(DetailCommandeRequest request) {
        Detail_Commande detailCommande = detailCommandeMapper.toEntity(request);
        
        // Charger l'article si l'ID est fourni
        if (request.getArticleId() != null) {
            Article article = articleRepository.findById(request.getArticleId())
                    .orElseThrow(() -> new RuntimeException("Article not found with id: " + request.getArticleId()));
            detailCommande.setArticle(article);
        }
        
        // Charger la commande si l'ID est fourni
        if (request.getCommandeId() != null) {
            Commande commande = commandeRepository.findById(request.getCommandeId())
                    .orElseThrow(() -> new RuntimeException("Commande not found with id: " + request.getCommandeId()));
            detailCommande.setCommande(commande);
        }
        
        Detail_Commande saved = detailCommandeRepository.save(detailCommande);
        return detailCommandeMapper.toResponse(saved);
    }

    @Override
    public List<DetailCommandeResponse> getAllDetailsCommandeDTO() {
        List<Detail_Commande> detailCommandes = detailCommandeRepository.findAll();
        List<DetailCommandeResponse> responses = new ArrayList<>();
        for (Detail_Commande detailCommande : detailCommandes) {
            responses.add(detailCommandeMapper.toResponse(detailCommande));
        }
        return responses;
    }

    @Override
    public DetailCommandeResponse getDetailCommandeByIdDTO(Long id) {
        Detail_Commande detailCommande = detailCommandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detail_Commande not found with id: " + id));
        return detailCommandeMapper.toResponse(detailCommande);
    }

    @Override
    public DetailCommandeResponse updateDetailCommandeDTO(Long id, DetailCommandeRequest request) {
        Detail_Commande existingDetailCommande = detailCommandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detail_Commande not found with id: " + id));
        
        // Mettre à jour les champs
        existingDetailCommande.setQuantiteArticle(request.getQuantiteArticle());
        existingDetailCommande.setSousTotalDetailArticle(request.getSousTotalDetailArticle());
        existingDetailCommande.setSousTotalDetailCommandeApresPromo(request.getSousTotalDetailCommandeApresPromo());
        
        // Mettre à jour l'article si l'ID est fourni
        if (request.getArticleId() != null) {
            Article article = articleRepository.findById(request.getArticleId())
                    .orElseThrow(() -> new RuntimeException("Article not found with id: " + request.getArticleId()));
            existingDetailCommande.setArticle(article);
        }
        
        // Mettre à jour la commande si l'ID est fourni
        if (request.getCommandeId() != null) {
            Commande commande = commandeRepository.findById(request.getCommandeId())
                    .orElseThrow(() -> new RuntimeException("Commande not found with id: " + request.getCommandeId()));
            existingDetailCommande.setCommande(commande);
        }
        
        Detail_Commande updated = detailCommandeRepository.save(existingDetailCommande);
        return detailCommandeMapper.toResponse(updated);
    }
}
