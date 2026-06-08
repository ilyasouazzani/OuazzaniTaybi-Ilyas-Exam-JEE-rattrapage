package ma.enset.ilyas.ouazzanitaybi.gestioncredits;

import lombok.RequiredArgsConstructor;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.entities.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.enums.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.repositories.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.security.entities.*;
import ma.enset.ilyas.ouazzanitaybi.gestioncredits.security.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final CreditRepository creditRepository;
    private final RemboursementRepository remboursementRepository;
    private final AppUserRepository appUserRepository;
    private final AppRoleRepository appRoleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        initRolesAndUsers();
        initClientsAndCredits();
    }

    private void initRolesAndUsers() {
        if (appRoleRepository.count() > 0) return;

        AppRole roleAdmin    = appRoleRepository.save(AppRole.builder().roleName("ROLE_ADMIN").build());
        AppRole roleEmploye  = appRoleRepository.save(AppRole.builder().roleName("ROLE_EMPLOYE").build());
        AppRole roleClient   = appRoleRepository.save(AppRole.builder().roleName("ROLE_CLIENT").build());

        appUserRepository.save(AppUser.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin1234"))
                .email("admin@banque.ma")
                .roles(List.of(roleAdmin, roleEmploye, roleClient))
                .build());

        appUserRepository.save(AppUser.builder()
                .username("employe1")
                .password(passwordEncoder.encode("employe1234"))
                .email("employe1@banque.ma")
                .roles(List.of(roleEmploye))
                .build());

        appUserRepository.save(AppUser.builder()
                .username("client1")
                .password(passwordEncoder.encode("client1234"))
                .email("client1@gmail.com")
                .roles(List.of(roleClient))
                .build());

        System.out.println(">>> Utilisateurs et rôles initialisés avec succès.");
    }

    private void initClientsAndCredits() {
        if (clientRepository.count() > 0) return;

        Client c1 = clientRepository.save(Client.builder()
                .nom("Ahmed Benali").email("ahmed.benali@example.ma").build());
        Client c2 = clientRepository.save(Client.builder()
                .nom("Fatima Zahra").email("fatima.zahra@example.ma").build());
        Client c3 = clientRepository.save(Client.builder()
                .nom("Karim Alaoui").email("karim.alaoui@example.ma").build());

        // Crédit personnel pour c1
        CreditPersonnel cp = new CreditPersonnel();
        cp.setClient(c1);
        cp.setDateDemande(LocalDate.of(2025, 1, 10));
        cp.setStatut(StatutCredit.ACCEPTE);
        cp.setDateAcception(LocalDate.of(2025, 1, 15));
        cp.setMontant(50000.0);
        cp.setDureeRemboursement(24);
        cp.setTauxInteret(5.5);
        cp.setMotif("Achat de voiture");
        creditRepository.save(cp);

        remboursementRepository.save(Remboursement.builder()
                .date(LocalDate.of(2025, 2, 15))
                .montant(2200.0)
                .type(TypeRemboursement.MENSUALITE)
                .credit(cp).build());

        remboursementRepository.save(Remboursement.builder()
                .date(LocalDate.of(2025, 3, 15))
                .montant(2200.0)
                .type(TypeRemboursement.MENSUALITE)
                .credit(cp).build());

        // Crédit immobilier pour c2
        CreditImmobilier ci = new CreditImmobilier();
        ci.setClient(c2);
        ci.setDateDemande(LocalDate.of(2025, 3, 5));
        ci.setStatut(StatutCredit.EN_COURS);
        ci.setMontant(800000.0);
        ci.setDureeRemboursement(240);
        ci.setTauxInteret(3.8);
        ci.setTypeBien(TypeBien.APPARTEMENT);
        creditRepository.save(ci);

        // Crédit professionnel pour c3
        CreditProfessionnel cpro = new CreditProfessionnel();
        cpro.setClient(c3);
        cpro.setDateDemande(LocalDate.of(2025, 4, 20));
        cpro.setStatut(StatutCredit.REJETE);
        cpro.setMontant(200000.0);
        cpro.setDureeRemboursement(60);
        cpro.setTauxInteret(6.2);
        cpro.setMotif("Acquisition de matériel");
        cpro.setRaisonSociale("Alaoui Tech SARL");
        creditRepository.save(cpro);

        System.out.println(">>> Données de test initialisées avec succès.");
    }
}
