package ma.enset.ilyas.ouazzanitaybi.gestioncredits.services;

import lombok.RequiredArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.StatutCredit;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.exceptions.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.mappers.GestionCreditsMapper;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class GestionCreditsServiceImpl implements GestionCreditsService {

    private final ClientRepository clientRepository;
    private final CreditRepository creditRepository;
    private final RemboursementRepository remboursementRepository;
    private final GestionCreditsMapper mapper;

    // ── Client ──────────────────────────────────────────────────────────────

    @Override
    public ClientDTO creerClient(ClientDTO clientDTO) {
        Client client = mapper.toClient(clientDTO);
        return mapper.toClientDTO(clientRepository.save(client));
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDTO obtenirClient(Long id) {
        return clientRepository.findById(id)
                .map(mapper::toClientDTO)
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> listerClients() {
        return clientRepository.findAll().stream()
                .map(mapper::toClientDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> rechercherClientParNom(String nom) {
        return clientRepository.findByNomContainingIgnoreCase(nom).stream()
                .map(mapper::toClientDTO)
                .toList();
    }

    @Override
    public ClientDTO mettreAJourClient(Long id, ClientDTO clientDTO) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
        client.setNom(clientDTO.getNom());
        client.setEmail(clientDTO.getEmail());
        return mapper.toClientDTO(clientRepository.save(client));
    }

    @Override
    public void supprimerClient(Long id) {
        if (!clientRepository.existsById(id)) throw new ClientNotFoundException(id);
        clientRepository.deleteById(id);
    }

    // ── Credit ──────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public CreditDTO obtenirCredit(Long id) {
        return creditRepository.findById(id)
                .map(mapper::toCreditDTO)
                .orElseThrow(() -> new CreditNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditDTO> listerCreditsParClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) throw new ClientNotFoundException(clientId);
        return creditRepository.findByClientId(clientId).stream()
                .map(mapper::toCreditDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditDTO> listerCreditsParStatut(StatutCredit statut) {
        return creditRepository.findByStatut(statut).stream()
                .map(mapper::toCreditDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditDTO> listerTousLesCredits() {
        return creditRepository.findAll().stream()
                .map(mapper::toCreditDTO)
                .toList();
    }

    @Override
    public CreditPersonnelDTO demanderCreditPersonnel(CreditPersonnelDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new ClientNotFoundException(dto.getClientId()));

        CreditPersonnel credit = new CreditPersonnel();
        fillCreditFromDTO(credit, dto, client);
        credit.setMotif(dto.getMotif());

        return mapper.toCreditPersonnelDTO(
                (CreditPersonnel) creditRepository.save(credit));
    }

    @Override
    public CreditImmobilierDTO demanderCreditImmobilier(CreditImmobilierDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new ClientNotFoundException(dto.getClientId()));

        CreditImmobilier credit = new CreditImmobilier();
        fillCreditFromDTO(credit, dto, client);
        credit.setTypeBien(dto.getTypeBien());

        return mapper.toCreditImmobilierDTO(
                (CreditImmobilier) creditRepository.save(credit));
    }

    @Override
    public CreditProfessionnelDTO demanderCreditProfessionnel(CreditProfessionnelDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new ClientNotFoundException(dto.getClientId()));

        CreditProfessionnel credit = new CreditProfessionnel();
        fillCreditFromDTO(credit, dto, client);
        credit.setMotif(dto.getMotif());
        credit.setRaisonSociale(dto.getRaisonSociale());

        return mapper.toCreditProfessionnelDTO(
                (CreditProfessionnel) creditRepository.save(credit));
    }

    @Override
    public CreditDTO changerStatutCredit(Long creditId, StatutCredit nouveauStatut) {
        Credit credit = creditRepository.findById(creditId)
                .orElseThrow(() -> new CreditNotFoundException(creditId));
        credit.setStatut(nouveauStatut);
        if (nouveauStatut == StatutCredit.ACCEPTE) {
            credit.setDateAcception(LocalDate.now());
        }
        return mapper.toCreditDTO(creditRepository.save(credit));
    }

    @Override
    public void supprimerCredit(Long id) {
        if (!creditRepository.existsById(id)) throw new CreditNotFoundException(id);
        creditRepository.deleteById(id);
    }

    // ── Remboursement ────────────────────────────────────────────────────────

    @Override
    public RemboursementDTO ajouterRemboursement(RemboursementDTO dto) {
        Credit credit = creditRepository.findById(dto.getCreditId())
                .orElseThrow(() -> new CreditNotFoundException(dto.getCreditId()));

        Remboursement remboursement = Remboursement.builder()
                .date(dto.getDate() != null ? dto.getDate() : LocalDate.now())
                .montant(dto.getMontant())
                .type(dto.getType())
                .credit(credit)
                .build();

        return mapper.toRemboursementDTO(remboursementRepository.save(remboursement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RemboursementDTO> listerRemboursementsParCredit(Long creditId) {
        if (!creditRepository.existsById(creditId)) throw new CreditNotFoundException(creditId);
        return remboursementRepository.findByCreditId(creditId).stream()
                .map(mapper::toRemboursementDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RemboursementDTO obtenirRemboursement(Long id) {
        return remboursementRepository.findById(id)
                .map(mapper::toRemboursementDTO)
                .orElseThrow(() -> new RemboursementNotFoundException(id));
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private void fillCreditFromDTO(Credit credit, CreditDTO dto, Client client) {
        credit.setDateDemande(dto.getDateDemande() != null ? dto.getDateDemande() : LocalDate.now());
        credit.setStatut(StatutCredit.EN_COURS);
        credit.setMontant(dto.getMontant());
        credit.setDureeRemboursement(dto.getDureeRemboursement());
        credit.setTauxInteret(dto.getTauxInteret());
        credit.setClient(client);
    }
}
