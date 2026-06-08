package ma.enset.ilyas.ouazzanitaybi.gestioncredits.dtos;

import lombok.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.TypeBien;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CreditImmobilierDTO extends CreditDTO {
    private TypeBien typeBien;
}
