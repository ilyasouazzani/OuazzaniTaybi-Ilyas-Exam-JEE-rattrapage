package ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "credits_personnels")
@DiscriminatorValue("PERSONNEL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CreditPersonnel extends Credit {

    private String motif;
}
