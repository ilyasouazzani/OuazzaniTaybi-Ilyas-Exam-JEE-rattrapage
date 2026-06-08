package ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "credits_professionnels")
@DiscriminatorValue("PROFESSIONNEL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CreditProfessionnel extends Credit {

    private String motif;

    private String raisonSociale;
}
