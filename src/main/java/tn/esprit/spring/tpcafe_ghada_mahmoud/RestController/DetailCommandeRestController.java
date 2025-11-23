package tn.esprit.spring.tpcafe_ghada_mahmoud.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeRequest;
import tn.esprit.spring.tpcafe_ghada_mahmoud.dto.DetailCommandeResponse;
import tn.esprit.spring.tpcafe_ghada_mahmoud.services.IDetail_CommandeService;

import java.util.List;

@RestController
@RequestMapping("/dc")
@RequiredArgsConstructor
public class DetailCommandeRestController {

    private final IDetail_CommandeService detailCommandeService;

    // ✅ GET all (DTO)
    @GetMapping
    public List<DetailCommandeResponse> getAllDetailsCommande() {
        return detailCommandeService.getAllDetailsCommandeDTO();
    }

    // ✅ GET by ID (DTO)
    @GetMapping("/{id}")
    public DetailCommandeResponse getDetailCommandeById(@PathVariable Long id) {
        return detailCommandeService.getDetailCommandeByIdDTO(id);
    }

    // ✅ POST (DTO)
    @PostMapping
    public DetailCommandeResponse addDetailCommande(@RequestBody DetailCommandeRequest request) {
        return detailCommandeService.addDetailCommandeDTO(request);
    }

    // ✅ PUT (update) (DTO)
    @PutMapping("/{id}")
    public DetailCommandeResponse updateDetailCommande(@PathVariable Long id, @RequestBody DetailCommandeRequest request) {
        return detailCommandeService.updateDetailCommandeDTO(id, request);
    }

    // ✅ DELETE by ID
    @DeleteMapping("/{id}")
    public void deleteDetailCommandeById(@PathVariable Long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }

    // ✅ DELETE all
    @DeleteMapping
    public void deleteAllDetailsCommande() {
        detailCommandeService.getAllDetailsCommande()
                .forEach(dc -> detailCommandeService.deleteDetailCommandeById(dc.getIdDetailCommande()));
    }
}
