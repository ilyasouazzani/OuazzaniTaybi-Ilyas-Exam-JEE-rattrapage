package ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.StatutCredit;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditDTO {
    private Long id;
    private LocalDate dateDemande;
    private StatutCredit statut;
    private LocalDate dateAcception;

    @NotNull @Positive
    private Double montant;

    @NotNull @Positive
    private Integer dureeRemboursement;

    @NotNull @Positive
    private Double tauxInteret;

    private Long clientId;
    private String typeCredit; // discriminateur retourné dans les réponses
}
