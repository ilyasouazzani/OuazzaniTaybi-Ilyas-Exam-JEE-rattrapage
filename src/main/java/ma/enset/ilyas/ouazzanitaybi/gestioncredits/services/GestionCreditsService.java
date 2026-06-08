package ma.enset.ilyas.ouazzanitaybi.gestioncredits.services;

import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.StatutCredit;

import java.util.List;

public interface GestionCreditsService {

    // ── Client ──────────────────────────────────────────────────────────────
    ClientDTO creerClient(ClientDTO clientDTO);
    ClientDTO obtenirClient(Long id);
    List<ClientDTO> listerClients();
    List<ClientDTO> rechercherClientParNom(String nom);
    ClientDTO mettreAJourClient(Long id, ClientDTO clientDTO);
    void supprimerClient(Long id);

    // ── Credit ──────────────────────────────────────────────────────────────
    CreditDTO obtenirCredit(Long id);
    List<CreditDTO> listerCreditsParClient(Long clientId);
    List<CreditDTO> listerCreditsParStatut(StatutCredit statut);
    List<CreditDTO> listerTousLesCredits();

    CreditPersonnelDTO demanderCreditPersonnel(CreditPersonnelDTO dto);
    CreditImmobilierDTO demanderCreditImmobilier(CreditImmobilierDTO dto);
    CreditProfessionnelDTO demanderCreditProfessionnel(CreditProfessionnelDTO dto);

    CreditDTO changerStatutCredit(Long creditId, StatutCredit nouveauStatut);
    void supprimerCredit(Long id);

    // ── Remboursement ────────────────────────────────────────────────────────
    RemboursementDTO ajouterRemboursement(RemboursementDTO dto);
    List<RemboursementDTO> listerRemboursementsParCredit(Long creditId);
    RemboursementDTO obtenirRemboursement(Long id);
}
