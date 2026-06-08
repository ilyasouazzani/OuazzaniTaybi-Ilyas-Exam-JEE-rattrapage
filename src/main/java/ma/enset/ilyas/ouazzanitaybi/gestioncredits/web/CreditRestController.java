package ma.enset.ilyas.ouazzanitaybi.gestioncredits.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.StatutCredit;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.services.GestionCreditsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
@RequiredArgsConstructor
@Tag(name = "Crédits", description = "Gestion des crédits bancaires (Personnel, Immobilier, Professionnel)")
public class CreditRestController {

    private final GestionCreditsService service;

    @PostMapping("/personnel")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Demander un crédit personnel")
    public ResponseEntity<CreditPersonnelDTO> demanderCreditPersonnel(
            @Valid @RequestBody CreditPersonnelDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.demanderCreditPersonnel(dto));
    }

    @PostMapping("/immobilier")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Demander un crédit immobilier")
    public ResponseEntity<CreditImmobilierDTO> demanderCreditImmobilier(
            @Valid @RequestBody CreditImmobilierDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.demanderCreditImmobilier(dto));
    }

    @PostMapping("/professionnel")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Demander un crédit professionnel")
    public ResponseEntity<CreditProfessionnelDTO> demanderCreditProfessionnel(
            @Valid @RequestBody CreditProfessionnelDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.demanderCreditProfessionnel(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Obtenir un crédit par son ID")
    public ResponseEntity<CreditDTO> obtenirCredit(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenirCredit(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Lister tous les crédits")
    public ResponseEntity<List<CreditDTO>> listerTousLesCredits() {
        return ResponseEntity.ok(service.listerTousLesCredits());
    }

    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Lister les crédits d'un client")
    public ResponseEntity<List<CreditDTO>> listerCreditsParClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(service.listerCreditsParClient(clientId));
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Lister les crédits par statut")
    public ResponseEntity<List<CreditDTO>> listerCreditsParStatut(@PathVariable StatutCredit statut) {
        return ResponseEntity.ok(service.listerCreditsParStatut(statut));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Changer le statut d'un crédit (accepter ou rejeter)")
    public ResponseEntity<CreditDTO> changerStatutCredit(
            @PathVariable Long id,
            @RequestParam StatutCredit statut) {
        return ResponseEntity.ok(service.changerStatutCredit(id, statut));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un crédit")
    public ResponseEntity<Void> supprimerCredit(@PathVariable Long id) {
        service.supprimerCredit(id);
        return ResponseEntity.noContent().build();
    }
}
