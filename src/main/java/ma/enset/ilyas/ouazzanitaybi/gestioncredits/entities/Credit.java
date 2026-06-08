package ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.StatutCredit;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "credits")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "TYPE_CREDIT", discriminatorType = DiscriminatorType.STRING)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Credit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDemande;

    @Enumerated(EnumType.STRING)
    private StatutCredit statut;

    private LocalDate dateAcception;

    @Column(nullable = false)
    private Double montant;

    @Column(nullable = false)
    private Integer dureeRemboursement; // en mois

    @Column(nullable = false)
    private Double tauxInteret;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Client client;

    @OneToMany(mappedBy = "credit", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Remboursement> remboursements;
}
