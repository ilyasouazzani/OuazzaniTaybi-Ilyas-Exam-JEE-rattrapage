package ma.enset.ilyas.ouazzanitaybi.gestioncredits.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.RemboursementDTO;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.services.GestionCreditsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/remboursements")
@RequiredArgsConstructor
@Tag(name = "Remboursements", description = "Gestion des remboursements de crédits")
public class RemboursementRestController {

    private final GestionCreditsService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Enregistrer un remboursement")
    public ResponseEntity<RemboursementDTO> ajouterRemboursement(
            @Valid @RequestBody RemboursementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.ajouterRemboursement(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Obtenir un remboursement par son ID")
    public ResponseEntity<RemboursementDTO> obtenirRemboursement(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenirRemboursement(id));
    }

    @GetMapping("/credit/{creditId}")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Lister les remboursements d'un crédit")
    public ResponseEntity<List<RemboursementDTO>> listerRemboursementsParCredit(
            @PathVariable Long creditId) {
        return ResponseEntity.ok(service.listerRemboursementsParCredit(creditId));
    }
}
