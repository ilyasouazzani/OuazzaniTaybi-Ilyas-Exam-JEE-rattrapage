package ma.enset.ilyas.ouazzanitaybi.gestioncredits.security.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String roleName; // ex: ROLE_ADMIN, ROLE_EMPLOYE, ROLE_CLIENT
}
