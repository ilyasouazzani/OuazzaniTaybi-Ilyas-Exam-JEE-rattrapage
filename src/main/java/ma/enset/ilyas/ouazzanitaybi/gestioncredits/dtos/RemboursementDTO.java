package ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.TypeRemboursement;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RemboursementDTO {
    private Long id;
    private LocalDate date;

    @NotNull @Positive
    private Double montant;

    private TypeRemboursement type;
    private Long creditId;
}
