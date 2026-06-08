package ma.enset.ilyas.ouazzanitaybi.gestioncredits.mappers;

import ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities.*;
import org.springframework.stereotype.Component;

@Component
public class GestionCreditsMapper {

    public ClientDTO toClientDTO(Client client) {
        return ClientDTO.builder()
                .id(client.getId())
                .nom(client.getNom())
                .email(client.getEmail())
                .build();
    }

    public Client toClient(ClientDTO dto) {
        return Client.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .email(dto.getEmail())
                .build();
    }

    public CreditDTO toCreditDTO(Credit credit) {
        if (credit instanceof CreditPersonnel cp) {
            return toCreditPersonnelDTO(cp);
        } else if (credit instanceof CreditImmobilier ci) {
            return toCreditImmobilierDTO(ci);
        } else if (credit instanceof CreditProfessionnel cpro) {
            return toCreditProfessionnelDTO(cpro);
        }
        return buildBaseCreditDTO(credit, new CreditDTO());
    }

    public CreditPersonnelDTO toCreditPersonnelDTO(CreditPersonnel credit) {
        CreditPersonnelDTO dto = new CreditPersonnelDTO();
        fillBaseCreditDTO(credit, dto);
        dto.setMotif(credit.getMotif());
        dto.setTypeCredit("PERSONNEL");
        return dto;
    }

    public CreditImmobilierDTO toCreditImmobilierDTO(CreditImmobilier credit) {
        CreditImmobilierDTO dto = new CreditImmobilierDTO();
        fillBaseCreditDTO(credit, dto);
        dto.setTypeBien(credit.getTypeBien());
        dto.setTypeCredit("IMMOBILIER");
        return dto;
    }

    public CreditProfessionnelDTO toCreditProfessionnelDTO(CreditProfessionnel credit) {
        CreditProfessionnelDTO dto = new CreditProfessionnelDTO();
        fillBaseCreditDTO(credit, dto);
        dto.setMotif(credit.getMotif());
        dto.setRaisonSociale(credit.getRaisonSociale());
        dto.setTypeCredit("PROFESSIONNEL");
        return dto;
    }

    public RemboursementDTO toRemboursementDTO(Remboursement remboursement) {
        return RemboursementDTO.builder()
                .id(remboursement.getId())
                .date(remboursement.getDate())
                .montant(remboursement.getMontant())
                .type(remboursement.getType())
                .creditId(remboursement.getCredit() != null ? remboursement.getCredit().getId() : null)
                .build();
    }

    private void fillBaseCreditDTO(Credit credit, CreditDTO dto) {
        dto.setId(credit.getId());
        dto.setDateDemande(credit.getDateDemande());
        dto.setStatut(credit.getStatut());
        dto.setDateAcception(credit.getDateAcception());
        dto.setMontant(credit.getMontant());
        dto.setDureeRemboursement(credit.getDureeRemboursement());
        dto.setTauxInteret(credit.getTauxInteret());
        dto.setClientId(credit.getClient() != null ? credit.getClient().getId() : null);
    }

    private CreditDTO buildBaseCreditDTO(Credit credit, CreditDTO dto) {
        fillBaseCreditDTO(credit, dto);
        return dto;
    }
}
