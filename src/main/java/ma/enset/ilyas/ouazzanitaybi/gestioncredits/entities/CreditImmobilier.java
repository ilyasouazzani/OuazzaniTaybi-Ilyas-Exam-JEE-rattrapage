package ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.TypeBien;

@Entity
@Table(name = "credits_immobiliers")
@DiscriminatorValue("IMMOBILIER")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CreditImmobilier extends Credit {

    @Enumerated(EnumType.STRING)
    private TypeBien typeBien;
}
