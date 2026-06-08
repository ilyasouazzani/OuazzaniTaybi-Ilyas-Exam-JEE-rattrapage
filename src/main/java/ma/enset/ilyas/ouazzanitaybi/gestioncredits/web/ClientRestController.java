package ma.enset.ilyas.ouazzanitaybi.gestioncredits.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.ClientDTO;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.services.GestionCreditsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Tag(name = "Clients", description = "Gestion des clients bancaires")
public class ClientRestController {

    private final GestionCreditsService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Créer un nouveau client")
    public ResponseEntity<ClientDTO> creerClient(@Valid @RequestBody ClientDTO clientDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.creerClient(clientDTO));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CLIENT', 'EMPLOYE', 'ADMIN')")
    @Operation(summary = "Obtenir un client par son ID")
    public ResponseEntity<ClientDTO> obtenirClient(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenirClient(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Lister tous les clients")
    public ResponseEntity<List<ClientDTO>> listerClients() {
        return ResponseEntity.ok(service.listerClients());
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Rechercher des clients par nom")
    public ResponseEntity<List<ClientDTO>> rechercherParNom(@RequestParam String nom) {
        return ResponseEntity.ok(service.rechercherClientParNom(nom));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
    @Operation(summary = "Mettre à jour un client")
    public ResponseEntity<ClientDTO> mettreAJourClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientDTO clientDTO) {
        return ResponseEntity.ok(service.mettreAJourClient(id, clientDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un client")
    public ResponseEntity<Void> supprimerClient(@PathVariable Long id) {
        service.supprimerClient(id);
        return ResponseEntity.noContent().build();
    }
}
